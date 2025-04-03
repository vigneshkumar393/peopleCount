package com.shloklabs.netcool.subscribers;

import com.shloklabs.netcool.Const.Consts;
import com.shloklabs.netcool.Processor.WebSocketClient;
import com.shloklabs.netcool.utils.Generic;

import javax.baja.alarm.BAlarmClass;
import javax.baja.alarm.BAlarmRecord;
import javax.baja.sys.BComponent;
import javax.baja.sys.BComponentEvent;
import javax.baja.sys.Subscriber;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class AlarmSubscriber extends Subscriber {
    private String url;
    private String port;
    private BlockingQueue<BComponentEvent> eventQueue;

    public AlarmSubscriber(String url,String port){
        this.url = url;
        this.port = port;
        this.eventQueue = new LinkedBlockingQueue<>();
        startEventProcessingThread();
    }

    private void startEventProcessingThread(){
        Thread eventProcessingThread = new Thread(()->{
           while (true){
               try{
                   BComponentEvent event = eventQueue.take();
                   parseEvent(event);
               }catch (InterruptedException e){
                   Thread.currentThread().interrupt();
                   break;
               }
           }
        });
        eventProcessingThread.start();
    }

    @Override
    public void event(BComponentEvent event){
        if(event.getId() == BComponentEvent.TOPIC_FIRED && event.getSourceComponent().getType().is(BAlarmClass.TYPE)){
            try{
                eventQueue.put(event);
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        }
    }

    private void parseEvent(BComponentEvent event){
        try{
            System.out.println("Subscribed");
            BAlarmRecord record = (BAlarmRecord) event.getValue();
            String alarmTypeAck = record.getAckState().toString();
            if(alarmTypeAck.equals("Unacked")){
                WebSocketClient.clientSideWebsocketRealtime(Consts.host,Generic.buildRecordToString(record),String.valueOf(Consts.port),Consts.sync_route);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

}

package com.shloklabs.netcool;

import com.shloklabs.netcool.Processor.HealthChecker;
import com.shloklabs.netcool.snhelper.component.SNBaseComponent;
import com.shloklabs.netcool.utils.HttpPost;
import com.shloklabs.netcool.utils.Logger;
import com.shloklabs.netcool.subscribers.AlarmSubscriber;

import javax.baja.alarm.BAlarmClass;
import javax.baja.alarm.BAlarmService;
import javax.baja.nre.annotations.NiagaraAction;
import javax.baja.nre.annotations.NiagaraProperty;
import javax.baja.nre.annotations.NiagaraType;
import javax.baja.sys.*;
import java.io.IOException;


@NiagaraType
@NiagaraProperty(name = "licenseKey", type = "String",  defaultValue = "")
@NiagaraProperty(name = "uniqueKey", type = "String",  defaultValue = "")
@NiagaraProperty(name = "errorMessage", type = "String",  defaultValue = "",flags = Flags.READONLY)
@NiagaraAction(name = "SyncAll",flags = Flags.READONLY)
public class BSNGroup extends BComponent implements SNBaseComponent {
  public String URL = null;
  public String PORT = null;
  AlarmSubscriber subscriber = new AlarmSubscriber(URL,PORT);
  String id = null;
//region /*+ ------------ BEGIN BAJA AUTO GENERATED CODE ------------ +*/
//@formatter:off
/*@ $com.shloklabs.netcool.BSNGroup(2009474822)1.0$ @*/
/* Generated Mon Mar 24 15:07:21 IST 2025 by Slot-o-Matic (c) Tridium, Inc. 2012-2025 */

  //region Property "licenseKey"

  /**
   * Slot for the {@code licenseKey} property.
   * @see #getLicenseKey
   * @see #setLicenseKey
   */
  public static final Property licenseKey = newProperty(0, "", null);

  /**
   * Get the {@code licenseKey} property.
   * @see #licenseKey
   */
  public String getLicenseKey() { return getString(licenseKey); }

  /**
   * Set the {@code licenseKey} property.
   * @see #licenseKey
   */
  public void setLicenseKey(String v) { setString(licenseKey, v, null); }

  //endregion Property "licenseKey"

  //region Property "uniqueKey"

  /**
   * Slot for the {@code uniqueKey} property.
   * @see #getUniqueKey
   * @see #setUniqueKey
   */
  public static final Property uniqueKey = newProperty(0, "", null);

  /**
   * Get the {@code uniqueKey} property.
   * @see #uniqueKey
   */
  public String getUniqueKey() { return getString(uniqueKey); }

  /**
   * Set the {@code uniqueKey} property.
   * @see #uniqueKey
   */
  public void setUniqueKey(String v) { setString(uniqueKey, v, null); }

  //endregion Property "uniqueKey"

  //region Property "errorMessage"

  /**
   * Slot for the {@code errorMessage} property.
   * @see #getErrorMessage
   * @see #setErrorMessage
   */
  public static final Property errorMessage = newProperty(Flags.READONLY, "", null);

  /**
   * Get the {@code errorMessage} property.
   * @see #errorMessage
   */
  public String getErrorMessage() { return getString(errorMessage); }

  /**
   * Set the {@code errorMessage} property.
   * @see #errorMessage
   */
  public void setErrorMessage(String v) { setString(errorMessage, v, null); }

  //endregion Property "errorMessage"

  //region Action "SyncAll"

  /**
   * Slot for the {@code SyncAll} action.
   * @see #SyncAll()
   */
  public static final Action SyncAll = newAction(Flags.READONLY, null);

  /**
   * Invoke the {@code SyncAll} action.
   * @see #SyncAll
   */
  public void SyncAll() { invoke(SyncAll, null, null); }

  //endregion Action "SyncAll"

  //region Type

  @Override
  public Type getType() { return TYPE; }
  public static final Type TYPE = Sys.loadType(BSNGroup.class);

  //endregion Type

//@formatter:on
//endregion /*+ ------------ END BAJA AUTO GENERATED CODE -------------- +*/


  public void changed(Property property,Context context){
    super.changed(property,context);
  }

  public void started() throws Exception {
    super.started();
    BAlarmService alarmService = (BAlarmService) Sys.getService(BAlarmService.TYPE);
    BAlarmClass[] res = alarmService.getChildren(BAlarmClass.class);
    for(BAlarmClass c:res){
      System.out.println("The class is"+c);
      subscriber.subscribe(c);
    }
    startTriggerStateThreads();
    HealthChecker.scheduleHealthMonitor();
  }

  @Override
  public void stopped() throws Exception {
    super.stopped();
  // subscriber.unsubscribeAll();
  }

  @Override

  public boolean hasvalidLicense(){
    return false;
  }

  private void startTriggerStateThreads() throws InterruptedException{
    Thread triggerStateThread = new Thread(()->{
      try{
        HttpPost.HttPostClient();
      }catch (IOException e) {
        e.printStackTrace();
      } catch (Exception e) {
        e.printStackTrace();
      }
    });
    triggerStateThread.start();
  }

  public  void doSyncAll() {
    try {
      BNetcoolNetwork[] networks = getChildren(BNetcoolNetwork.class);
      for (BNetcoolNetwork network : networks) {
        network.doSync();
      }
    } catch (Exception e) {
      Logger.Error(e.getMessage());
    }
  }

  public void checkValidLicense(){

  }

  public String getId() {
    if (id == null) id = String.valueOf(hashCode());
    return id;
  }


}

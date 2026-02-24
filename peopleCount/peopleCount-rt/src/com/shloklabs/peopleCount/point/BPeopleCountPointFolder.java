/*
 * Copyright 2025 shloklabs. All Rights Reserved.
 */

package com.shloklabs.peopleCount.point;

import javax.baja.nre.annotations.NiagaraType;
import javax.baja.sys.Sys;
import javax.baja.sys.Type;

import com.tridium.ndriver.point.BNPointFolder;

import com.shloklabs.peopleCount.*;

/**
 * BNetcoolPointFolder
 *
 * @author   shloklabs on 24 Mar 2025
 */
@NiagaraType
public class BPeopleCountPointFolder
  extends BNPointFolder
{
//region /*+ ------------ BEGIN BAJA AUTO GENERATED CODE ------------ +*/
//@formatter:off
/*@ $com.shloklabs.peopleCount.point.BPeopleCountPointFolder(2979906276)1.0$ @*/
/* Generated Tue Feb 24 15:47:34 IST 2026 by Slot-o-Matic (c) Tridium, Inc. 2012-2026 */

  //region Type

  @Override
  public Type getType() { return TYPE; }
  public static final Type TYPE = Sys.loadType(BPeopleCountPointFolder.class);

  //endregion Type

//@formatter:on
//endregion /*+ ------------ END BAJA AUTO GENERATED CODE -------------- +*/
////////////////////////////////////////////////////////////////
// Access
////////////////////////////////////////////////////////////////

  /**
   * Get the network cast to a BNetcoolNetwork.
   *
   * @return network as a BNetcoolNetwork.
   */
  public final BPeopleCountlNetwork getNetcoolNetwork()
  {
    return (BPeopleCountlNetwork) getNetwork();
  }

  /**
   * Get the device cast to a BNetcoolDevice.
   *
   * @return device as a BNetcoolDevice.
   */
  public final BPeopleCountDevice getNetcoolDevice()
  {
    return (BPeopleCountDevice) getDevice();
  }
}

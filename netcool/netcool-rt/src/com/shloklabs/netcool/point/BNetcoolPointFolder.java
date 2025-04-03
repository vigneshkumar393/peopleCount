/*
 * Copyright 2025 shloklabs. All Rights Reserved.
 */

package com.shloklabs.netcool.point;

import javax.baja.nre.annotations.NiagaraType;
import javax.baja.sys.Sys;
import javax.baja.sys.Type;

import com.tridium.ndriver.point.BNPointFolder;

import com.shloklabs.netcool.*;

/**
 * BNetcoolPointFolder
 *
 * @author   shloklabs on 24 Mar 2025
 */
@NiagaraType
public class BNetcoolPointFolder
  extends BNPointFolder
{
//region /*+ ------------ BEGIN BAJA AUTO GENERATED CODE ------------ +*/
//@formatter:off
/*@ $com.shloklabs.netcool.point.BNetcoolPointFolder(2979906276)1.0$ @*/
/* Generated Mon Mar 24 13:06:25 IST 2025 by Slot-o-Matic (c) Tridium, Inc. 2012-2025 */

  //region Type

  @Override
  public Type getType() { return TYPE; }
  public static final Type TYPE = Sys.loadType(BNetcoolPointFolder.class);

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
  public final BNetcoolNetwork getNetcoolNetwork()
  {
    return (BNetcoolNetwork) getNetwork();
  }

  /**
   * Get the device cast to a BNetcoolDevice.
   *
   * @return device as a BNetcoolDevice.
   */
  public final BNetcoolDevice getNetcoolDevice()
  {
    return (BNetcoolDevice) getDevice();
  }
}

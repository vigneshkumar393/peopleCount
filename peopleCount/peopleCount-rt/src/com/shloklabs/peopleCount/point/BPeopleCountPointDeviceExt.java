/*
 * Copyright 2025 shloklabs. All Rights Reserved.
 */

package com.shloklabs.peopleCount.point;

import javax.baja.nre.annotations.NiagaraProperty;
import javax.baja.nre.annotations.NiagaraType;
import javax.baja.sys.Property;
import javax.baja.sys.Sys;
import javax.baja.sys.Type;

import com.tridium.ndriver.discover.*;
import com.tridium.ndriver.point.*;

import com.shloklabs.peopleCount.*;

/**
 * BPeopleCountPointDeviceExt is a container for netcool proxy points.
 *
 * @author shloklabs on 24 Mar 2025
 */
@NiagaraType
@NiagaraProperty(
  name = "discoveryPreferences",
  type = "BPeopleCountPointDiscoveryPreferences",
  defaultValue = "new BPeopleCountPointDiscoveryPreferences()",
  override = true
)
public class BPeopleCountPointDeviceExt
  extends BNPointDeviceExt
{
//region /*+ ------------ BEGIN BAJA AUTO GENERATED CODE ------------ +*/
//@formatter:off
/*@ $com.shloklabs.peopleCount.point.BPeopleCountPointDeviceExt(3301245673)1.0$ @*/
/* Generated Tue Feb 24 15:47:34 IST 2026 by Slot-o-Matic (c) Tridium, Inc. 2012-2026 */

  //region Property "discoveryPreferences"

  /**
   * Slot for the {@code discoveryPreferences} property.
   * @see #getDiscoveryPreferences
   * @see #setDiscoveryPreferences
   */
  public static final Property discoveryPreferences = newProperty(0, new BPeopleCountPointDiscoveryPreferences(), null);

  //endregion Property "discoveryPreferences"

  //region Type

  @Override
  public Type getType() { return TYPE; }
  public static final Type TYPE = Sys.loadType(BPeopleCountPointDeviceExt.class);

  //endregion Type

//@formatter:on
//endregion /*+ ------------ END BAJA AUTO GENERATED CODE -------------- +*/

////////////////////////////////////////////////////////////////
// Access
////////////////////////////////////////////////////////////////

  /**
   * Get the network cast to a BPeopleCountNetwork.
   *
   * @return network as a BPeopleCountNetwork.
   */
  public final BPeopleCountlNetwork getPeopleCountNetwork()
  {
    return (BPeopleCountlNetwork) getNetwork();
  }

  /**
   * Get the device cast to a BPeopleCountDevice.
   *
   * @return device as a BPeopleCountDevice.
   */
  public final BPeopleCountDevice getPeopleCountDevice()
  {
    return (BPeopleCountDevice) getDevice();
  }

////////////////////////////////////////////////////////////////
// PointDeviceExt
////////////////////////////////////////////////////////////////

  /**
   * @return the Device type.
   */
  public Type getDeviceType()
  {
    return BPeopleCountDevice.TYPE;
  }

  /**
   * @return the PointFolder type.
   */
  public Type getPointFolderType()
  {
    return BPeopleCountPointFolder.TYPE;
  }

  /**
   * @return the ProxyExt type.
   */
  public Type getProxyExtType()
  {
    return BPeopleCountProxyExt.TYPE;
  }

////////////////////////////////////////////////////////////////
//BINDiscoveryHost
////////////////////////////////////////////////////////////////

  /**
   * Call back for discoveryJob to get an array of discovery objects.
   * Override point for driver specific discovery.
   */
  public BINDiscoveryObject[] getDiscoveryObjects(BNDiscoveryPreferences prefs)
    throws Exception
  {
    //
    // TODO  get array of discovery objects
    //
//    Array<??> a = new Array<>(??.class);
//    for(??)
//     a.add(new BPeopleCountPointDiscoveryLeaf(??));
//    return a.trim();
    return null;
  }
}

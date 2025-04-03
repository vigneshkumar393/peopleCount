/*
 * Copyright 2025 shloklabs. All Rights Reserved.
 */

package com.shloklabs.netcool.point;

import javax.baja.nre.annotations.NiagaraType;
import javax.baja.sys.Sys;
import javax.baja.sys.Type;

import com.tridium.ndriver.discover.BNDiscoveryPreferences;

/**
 * BNetcoolPointDiscoveryPreferences controls the type of discovery leafs using during
 * point discovery for netcool
 *
 * @author shloklabs on 24 Mar 2025
 */
@NiagaraType
public class BNetcoolPointDiscoveryPreferences
  extends BNDiscoveryPreferences
{
//region /*+ ------------ BEGIN BAJA AUTO GENERATED CODE ------------ +*/
//@formatter:off
/*@ $com.shloklabs.netcool.point.BNetcoolPointDiscoveryPreferences(2979906276)1.0$ @*/
/* Generated Mon Mar 24 13:06:25 IST 2025 by Slot-o-Matic (c) Tridium, Inc. 2012-2025 */

  //region Type

  @Override
  public Type getType() { return TYPE; }
  public static final Type TYPE = Sys.loadType(BNetcoolPointDiscoveryPreferences.class);

  //endregion Type

//@formatter:on
//endregion /*+ ------------ END BAJA AUTO GENERATED CODE -------------- +*/
  public BNetcoolPointDiscoveryPreferences()
  {
  }

  public Type getDiscoveryLeafType()
  {
    return BNetcoolPointDiscoveryLeaf.TYPE;
  }
}

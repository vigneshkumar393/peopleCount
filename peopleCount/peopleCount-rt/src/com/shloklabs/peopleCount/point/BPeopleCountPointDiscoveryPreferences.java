/*
 * Copyright 2025 shloklabs. All Rights Reserved.
 */

package com.shloklabs.peopleCount.point;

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
public class BPeopleCountPointDiscoveryPreferences
  extends BNDiscoveryPreferences
{
//region /*+ ------------ BEGIN BAJA AUTO GENERATED CODE ------------ +*/
//@formatter:off
/*@ $com.shloklabs.peopleCount.point.BPeopleCountPointDiscoveryPreferences(2979906276)1.0$ @*/
/* Generated Tue Feb 24 15:47:34 IST 2026 by Slot-o-Matic (c) Tridium, Inc. 2012-2026 */

  //region Type

  @Override
  public Type getType() { return TYPE; }
  public static final Type TYPE = Sys.loadType(BPeopleCountPointDiscoveryPreferences.class);

  //endregion Type

//@formatter:on
//endregion /*+ ------------ END BAJA AUTO GENERATED CODE -------------- +*/
  public BPeopleCountPointDiscoveryPreferences()
  {
  }

  public Type getDiscoveryLeafType()
  {
    return BPeopleCountPointDiscoveryLeaf.TYPE;
  }
}

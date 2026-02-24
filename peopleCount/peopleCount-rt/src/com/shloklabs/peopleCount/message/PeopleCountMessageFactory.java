/*
 * Copyright 2025 shloklabs. All Rights Reserved.
 */

package com.shloklabs.peopleCount.message;

import com.tridium.ndriver.comm.IMessageFactory;
import com.tridium.ndriver.comm.LinkMessage;
import com.tridium.ndriver.comm.NMessage;

/**
 * NetcoolMessageFactory implementation of IMessageFactory.
 *
 * @author shloklabs on 24 Mar 2025
 */
public class PeopleCountMessageFactory
  implements IMessageFactory
{
  public PeopleCountMessageFactory()
  {
  }

  public NMessage makeMessage(LinkMessage lm)
    throws Exception
  {
    //
    // TODO - convert linkMessage driver specific NMessage
    return null;
  }
}

package com.airtribe.meditrack.util;

import java.util.concurrent.atomic.AtomicInteger;

public final class IdGenerator {
  private static final AtomicInteger COUNTER;

  static {
    COUNTER = new AtomicInteger(1000);
  }

  private IdGenerator() {}

  public static int nextId() {
    return COUNTER.incrementAndGet();
  }
}


package com.airtribe.meditrack.util;

import java.util.Arrays;
import java.util.List;

public final class CSVUtil {
  private CSVUtil() {}

  public static List<String> splitLine(String line) {
    if (line == null || line.isEmpty()) {
      return List.of();
    }
    return Arrays.asList(line.split(","));
  }
}


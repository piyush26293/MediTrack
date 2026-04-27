package com.airtribe.meditrack.util;

import com.airtribe.meditrack.exception.InvalidDataException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public final class DateUtil {
  private static final DateTimeFormatter UI_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

  private DateUtil() {}

  public static LocalDateTime parseDateTime(String value) {
    try {
      return LocalDateTime.parse(value, UI_FORMAT);
    } catch (DateTimeParseException ex) {
      throw new InvalidDataException("Invalid date-time format. Expected yyyy-MM-dd HH:mm", ex);
    }
  }
}


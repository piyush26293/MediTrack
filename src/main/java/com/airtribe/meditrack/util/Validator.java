package com.airtribe.meditrack.util;

public final class Validator {
  private Validator() {}

  public static boolean isValidName(String name) {
    return name != null && !name.trim().isEmpty() && name.trim().length() >= 2;
  }

  public static boolean isValidAge(int age) {
    return age > 0 && age < 130;
  }

  public static boolean isValidAmount(double amount) {
    return amount >= 0;
  }
}


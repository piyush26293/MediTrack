package com.airtribe.meditrack.interface_;

import java.util.List;

public interface Searchable<T> {
  List<T> searchByName(String name);

  default boolean isBlank(String value) {
    return value == null || value.trim().isEmpty();
  }
}


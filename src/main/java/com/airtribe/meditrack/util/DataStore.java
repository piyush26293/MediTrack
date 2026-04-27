package com.airtribe.meditrack.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class DataStore<T> {
  private final Map<Integer, T> storage = new LinkedHashMap<>();

  public void put(int id, T value) {
    storage.put(id, value);
  }

  public Optional<T> get(int id) {
    return Optional.ofNullable(storage.get(id));
  }

  public List<T> getAll() {
    return Collections.unmodifiableList(new ArrayList<>(storage.values()));
  }

  public Optional<T> remove(int id) {
    return Optional.ofNullable(storage.remove(id));
  }
}


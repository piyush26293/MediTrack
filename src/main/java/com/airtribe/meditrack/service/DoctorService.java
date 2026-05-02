package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.interface_.Searchable;
import com.airtribe.meditrack.util.DataStore;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class DoctorService implements Searchable<Doctor> {
  private final DataStore<Doctor> doctors = new DataStore<>();

  public void create(Doctor doctor) {
    doctors.put(doctor.getId(), doctor);
  }

  public Optional<Doctor> getById(int id) {
    return doctors.get(id);
  }

  public List<Doctor> getAll() {
    return doctors.getAll();
  }

  public List<Doctor> filterBySpecialization(Specialization specialization) {
    return doctors.getAll().stream()
        .filter(d -> d.getSpecialization() == specialization)
        .collect(Collectors.toList());
  }

  @Override
  public List<Doctor> searchByName(String name) {
    if (isBlank(name)) {
      return List.of();
    }
    String q = name.trim().toLowerCase();
    return doctors.getAll().stream()
        .filter(d -> d.getName().toLowerCase().contains(q))
        .collect(Collectors.toList());
  }
}


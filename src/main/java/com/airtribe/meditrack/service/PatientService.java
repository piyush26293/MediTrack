package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.util.DataStore;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class PatientService {
  private final DataStore<Patient> patients = new DataStore<>();

  public void create(Patient patient) {
    patients.put(patient.getId(), patient);
  }

  public List<Patient> getAll() {
    return patients.getAll();
  }

  // Overloading demo: searchPatient by id / name / age
  public Optional<Patient> searchPatient(int id) {
    return patients.get(id);
  }

  public List<Patient> searchPatient(String name) {
    if (name == null || name.trim().isEmpty()) {
      return List.of();
    }
    String q = name.trim().toLowerCase();
    return patients.getAll().stream()
        .filter(p -> p.getName().toLowerCase().contains(q))
        .collect(Collectors.toList());
  }

  public List<Patient> searchPatient(int minAge, int maxAge) {
    return patients.getAll().stream()
        .filter(p -> p.getAge() >= minAge && p.getAge() <= maxAge)
        .collect(Collectors.toList());
  }
}


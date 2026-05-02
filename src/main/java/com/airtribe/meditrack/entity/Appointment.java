package com.airtribe.meditrack.entity;

import java.time.LocalDateTime;
import java.util.Objects;

public class Appointment extends MedicalEntity implements Cloneable {
  private Doctor doctor;
  private Patient patient;
  private LocalDateTime when;
  private AppointmentStatus status;

  public Appointment(
      int id, Doctor doctor, Patient patient, LocalDateTime when, AppointmentStatus status) {
    super(id);
    this.doctor = Objects.requireNonNull(doctor, "doctor");
    this.patient = Objects.requireNonNull(patient, "patient");
    this.when = Objects.requireNonNull(when, "when");
    this.status = Objects.requireNonNull(status, "status");
  }

  public Doctor getDoctor() {
    return doctor;
  }

  public Patient getPatient() {
    return patient;
  }

  public LocalDateTime getWhen() {
    return when;
  }

  public void setWhen(LocalDateTime when) {
    this.when = Objects.requireNonNull(when, "when");
  }

  public AppointmentStatus getStatus() {
    return status;
  }

  public void setStatus(AppointmentStatus status) {
    this.status = Objects.requireNonNull(status, "status");
  }

  @Override
  public Appointment clone() {
    try {
      Appointment cloned = (Appointment) super.clone();
      cloned.doctor = new Doctor(
          doctor.getId(),
          doctor.getName(),
          doctor.getAge(),
          doctor.getSpecialization(),
          doctor.getConsultationFee());
      cloned.patient = patient.clone();
      cloned.when = LocalDateTime.from(this.when);
      cloned.status = this.status;
      return cloned;
    } catch (CloneNotSupportedException e) {
      throw new IllegalStateException("Clone not supported", e);
    }
  }

  @Override
  public String toString() {
    return "Appointment{id="
        + getId()
        + ", doctorId="
        + doctor.getId()
        + ", patientId="
        + patient.getId()
        + ", when="
        + when
        + ", status="
        + status
        + "}";
  }
}


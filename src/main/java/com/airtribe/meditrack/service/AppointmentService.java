package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.AppointmentStatus;
import com.airtribe.meditrack.entity.Bill;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class AppointmentService {
  private final DataStore<Appointment> appointments = new DataStore<>();
  private final DoctorService doctorService;
  private final PatientService patientService;

  public AppointmentService(DoctorService doctorService, PatientService patientService) {
    this.doctorService = doctorService;
    this.patientService = patientService;
  }

  public void create(Appointment appointment) {
    appointments.put(appointment.getId(), appointment);
  }

  public List<Appointment> getAll() {
    return appointments.getAll();
  }

  public Appointment createAppointment(int doctorId, int patientId, LocalDateTime when) {
    Doctor doctor =
        doctorService
            .getById(doctorId)
            .orElseThrow(() -> new InvalidDataException("Doctor not found: " + doctorId));
    Patient patient =
        patientService
            .searchPatient(patientId)
            .orElseThrow(() -> new InvalidDataException("Patient not found: " + patientId));

    Appointment appointment =
        new Appointment(IdGenerator.nextId(), doctor, patient, when, AppointmentStatus.CONFIRMED);
    appointments.put(appointment.getId(), appointment);
    return appointment;
  }

  public Optional<Appointment> getById(int id) {
    return appointments.get(id);
  }

  public Appointment cancelAppointment(int id) {
    Appointment appt =
        appointments
            .get(id)
            .orElseThrow(() -> new AppointmentNotFoundException("Appointment not found: " + id));
    appt.setStatus(AppointmentStatus.CANCELLED);
    return appt;
  }

  public Bill generateBill(int appointmentId) {
    Appointment appt =
        appointments
            .get(appointmentId)
            .orElseThrow(
                () -> new AppointmentNotFoundException("Appointment not found: " + appointmentId));
    double amount = appt.getDoctor().getConsultationFee();
    return new Bill(IdGenerator.nextId(), appointmentId, amount);
  }
}


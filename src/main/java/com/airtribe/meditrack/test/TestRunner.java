package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.AppointmentStatus;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.service.AppointmentService;
import com.airtribe.meditrack.service.DoctorService;
import com.airtribe.meditrack.service.PatientService;
import com.airtribe.meditrack.util.IdGenerator;

import java.time.LocalDateTime;

public final class TestRunner {
  private TestRunner() {}

  public static void main(String[] args) {
    DoctorService doctorService = new DoctorService();
    PatientService patientService = new PatientService();
    AppointmentService appointmentService = new AppointmentService(doctorService, patientService);

    Doctor doctor = new Doctor(IdGenerator.nextId(), "Dr. Test", 45, Specialization.GENERAL, 100);
    Patient patient = new Patient(IdGenerator.nextId(), "Patient Test", 25, "Cough");

    doctorService.create(doctor);
    patientService.create(patient);

    Appointment created =
        appointmentService.createAppointment(doctor.getId(), patient.getId(), LocalDateTime.now());
    assert created.getStatus() == AppointmentStatus.CONFIRMED;

    Appointment clone = created.clone();
    assert clone != created;
    assert clone.getPatient() != created.getPatient();

    System.out.println("Manual TestRunner passed");
  }
}


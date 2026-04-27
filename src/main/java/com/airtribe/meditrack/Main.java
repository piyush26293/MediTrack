package com.airtribe.meditrack;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.AppointmentStatus;
import com.airtribe.meditrack.entity.Bill;
import com.airtribe.meditrack.entity.BillSummary;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.service.AppointmentService;
import com.airtribe.meditrack.service.DoctorService;
import com.airtribe.meditrack.service.PatientService;
import com.airtribe.meditrack.util.DateUtil;
import com.airtribe.meditrack.util.IdGenerator;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Scanner;

public final class Main {
  private static final DoctorService doctorService = new DoctorService();
  private static final PatientService patientService = new PatientService();
  private static final AppointmentService appointmentService =
      new AppointmentService(doctorService, patientService);

  private Main() {}

  public static void main(String[] args) {
    boolean loadData = false;
    for (String arg : args) {
      if ("--loadData".equals(arg)) {
        loadData = true;
      }
    }
    if (loadData) {
      System.out.println("--loadData enabled (CSV loading is optional in this starter)");
    }

    seedSampleData();
    runMenu();
  }

  private static void runMenu() {
    try (Scanner scanner = new Scanner(System.in)) {
      while (true) {
        System.out.println("\n" + Constants.APP_NAME);
        System.out.println("1. List doctors");
        System.out.println("2. List patients");
        System.out.println("3. Create appointment");
        System.out.println("4. Cancel appointment");
        System.out.println("5. Generate bill");
        System.out.println("0. Exit");
        System.out.print("Choose: ");

        String choice = scanner.nextLine().trim();
        try {
          switch (choice) {
            case "1" -> doctorService.getAll().forEach(System.out::println);
            case "2" -> patientService.getAll().forEach(System.out::println);
            case "3" -> createAppointment(scanner);
            case "4" -> cancelAppointment(scanner);
            case "5" -> generateBill(scanner);
            case "0" -> {
              return;
            }
            default -> System.out.println("Invalid choice");
          }
        } catch (InvalidDataException | AppointmentNotFoundException ex) {
          System.out.println("Error: " + ex.getMessage());
        }
      }
    }
  }

  private static void createAppointment(Scanner scanner) {
    System.out.print("Doctor id: ");
    int doctorId = Integer.parseInt(scanner.nextLine().trim());
    System.out.print("Patient id: ");
    int patientId = Integer.parseInt(scanner.nextLine().trim());
    System.out.print("Date-time (yyyy-MM-dd HH:mm): ");
    LocalDateTime when = DateUtil.parseDateTime(scanner.nextLine().trim());

    Appointment appointment = appointmentService.createAppointment(doctorId, patientId, when);
    System.out.println("Created: " + appointment);
  }

  private static void cancelAppointment(Scanner scanner) {
    System.out.print("Appointment id: ");
    int appointmentId = Integer.parseInt(scanner.nextLine().trim());
    Appointment appt = appointmentService.cancelAppointment(appointmentId);
    System.out.println("Cancelled: " + appt);
  }

  private static void generateBill(Scanner scanner) {
    System.out.print("Appointment id: ");
    int appointmentId = Integer.parseInt(scanner.nextLine().trim());
    Bill bill = appointmentService.generateBill(appointmentId);
    BillSummary summary = bill.getSummary();
    System.out.println("Bill: " + bill);
    System.out.println("Summary: " + summary);
  }

  private static void seedSampleData() {
    Doctor doctor1 = new Doctor(IdGenerator.nextId(), "Dr. Asha", 40, Specialization.CARDIOLOGY, 500);
    Doctor doctor2 = new Doctor(IdGenerator.nextId(), "Dr. Rahul", 35, Specialization.DERMATOLOGY, 350);
    doctorService.create(doctor1);
    doctorService.create(doctor2);

    Patient patient1 = new Patient(IdGenerator.nextId(), "Neha", 28, "Fever");
    Patient patient2 = new Patient(IdGenerator.nextId(), "Aman", 31, "Rash");
    patientService.create(patient1);
    patientService.create(patient2);

    Optional<Doctor> d = doctorService.getById(doctor1.getId());
    Optional<Patient> p = patientService.searchPatient(patient1.getId());
    if (d.isPresent() && p.isPresent()) {
      Appointment a =
          new Appointment(
              IdGenerator.nextId(),
              d.get(),
              p.get(),
              LocalDateTime.now().plusDays(1),
              AppointmentStatus.CONFIRMED);
      appointmentService.create(a);
    }
  }
}


package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.Validator;

import java.util.Objects;

public class Doctor extends Person {
  private Specialization specialization;
  private double consultationFee;

  public Doctor(int id, String name, int age, Specialization specialization, double consultationFee) {
    super(id, name, age);
    setSpecialization(specialization);
    setConsultationFee(consultationFee);
  }

  public Specialization getSpecialization() {
    return specialization;
  }

  public void setSpecialization(Specialization specialization) {
    this.specialization = Objects.requireNonNull(specialization, "specialization");
  }

  public double getConsultationFee() {
    return consultationFee;
  }

  public void setConsultationFee(double consultationFee) {
    if (!Validator.isValidAmount(consultationFee)) {
      throw new InvalidDataException("Invalid consultation fee");
    }
    this.consultationFee = consultationFee;
  }

  @Override
  public String toString() {
    return "Doctor{id="
        + getId()
        + ", name='"
        + getName()
        + "', age="
        + getAge()
        + ", specialization="
        + specialization
        + ", fee="
        + consultationFee
        + "}";
  }
}


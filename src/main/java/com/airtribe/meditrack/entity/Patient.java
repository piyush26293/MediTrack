package com.airtribe.meditrack.entity;

import java.util.Objects;

public class Patient extends Person implements Cloneable {
  private String symptoms;

  public Patient(int id, String name, int age, String symptoms) {
    super(id, name, age);
    setSymptoms(symptoms);
  }

  public String getSymptoms() {
    return symptoms;
  }

  public void setSymptoms(String symptoms) {
    this.symptoms = Objects.requireNonNullElse(symptoms, "").trim();
  }

  @Override
  public Patient clone() {
    try {
      Patient cloned = (Patient) super.clone();
      cloned.symptoms = new String(this.symptoms);
      return cloned;
    } catch (CloneNotSupportedException e) {
      throw new IllegalStateException("Clone not supported", e);
    }
  }

  @Override
  public String toString() {
    return "Patient{id="
        + getId()
        + ", name='"
        + getName()
        + "', age="
        + getAge()
        + ", symptoms='"
        + symptoms
        + "'}";
  }
}


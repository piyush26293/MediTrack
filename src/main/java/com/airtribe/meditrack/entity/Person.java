package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.Validator;

public class Person extends MedicalEntity {
  private String name;
  private int age;

  public Person(int id, String name, int age) {
    super(id);
    setName(name);
    setAge(age);
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    if (!Validator.isValidName(name)) {
      throw new InvalidDataException("Invalid name");
    }
    this.name = name.trim();
  }

  public int getAge() {
    return age;
  }

  public void setAge(int age) {
    if (!Validator.isValidAge(age)) {
      throw new InvalidDataException("Invalid age");
    }
    this.age = age;
  }
}


package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.constants.Constants;

public class Bill extends MedicalEntity {
  private final int appointmentId;
  private final double baseAmount;

  public Bill(int id, int appointmentId, double baseAmount) {
    super(id);
    this.appointmentId = appointmentId;
    this.baseAmount = baseAmount;
  }

  public int getAppointmentId() {
    return appointmentId;
  }

  public double getBaseAmount() {
    return baseAmount;
  }

  public BillSummary getSummary() {
    double tax = baseAmount * Constants.TAX_RATE;
    return new BillSummary(baseAmount, tax, baseAmount + tax);
  }

  @Override
  public String toString() {
    return "Bill{id="
        + getId()
        + ", appointmentId="
        + appointmentId
        + ", baseAmount="
        + baseAmount
        + "}";
  }
}


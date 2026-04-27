package com.airtribe.meditrack.entity;

public final class BillSummary {
  private final double baseAmount;
  private final double taxAmount;
  private final double totalAmount;

  public BillSummary(double baseAmount, double taxAmount, double totalAmount) {
    this.baseAmount = baseAmount;
    this.taxAmount = taxAmount;
    this.totalAmount = totalAmount;
  }

  public double getBaseAmount() {
    return baseAmount;
  }

  public double getTaxAmount() {
    return taxAmount;
  }

  public double getTotalAmount() {
    return totalAmount;
  }

  @Override
  public String toString() {
    return "BillSummary{base="
        + baseAmount
        + ", tax="
        + taxAmount
        + ", total="
        + totalAmount
        + "}";
  }
}


package com.airtribe.meditrack.interface_;

import com.airtribe.meditrack.entity.Bill;

public interface Payable {
  Bill generateBill();

  default String paymentMessage() {
    return "Payment is due";
  }
}


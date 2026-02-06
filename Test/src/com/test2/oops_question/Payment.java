package com.test2.oops_question;

abstract class Payment {


    abstract void pay(int amount);
}


class CreditCardPayment extends Payment {


    void pay(int amount) {
        System.out.println("Paymentusing Credit Card");
        System.out.println("Amount Paid: ₹" + amount);
    }
}


class UPIPayment extends Payment {


    void pay(int amount) {
        System.out.println("Payment made using UPI");
        System.out.println("Amount Paid: ₹" + amount);
    }
}





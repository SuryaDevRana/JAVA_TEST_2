package com.test2.oops_question;

public class Main {


        public static void main(String[] args) {


            CreditCardPayment payment = new CreditCardPayment();
            payment.pay(1500);

            System.out.println(" ");

            payment = new CreditCardPayment();
            payment.pay(800);
        }
    }



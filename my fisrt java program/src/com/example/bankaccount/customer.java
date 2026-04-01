package com.example.bankaccount;

public class customer {
    public static void main(String[] args) {
        bank customer = new bank(999,"sahil");
        customer.depositMoney(400);
        System.out.println(customer.withDraw(500));
        customer.depositMoney(0);
        customer.withDraw(-66);
    }

}

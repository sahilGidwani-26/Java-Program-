package com.example.bankaccount;

public class bank {
    private int accountNumber;
    private String holderName;
    private int balance;

    public bank(int accountNumber, String holderName) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
    }
        public void depositMoney(double money){
            if(money <=0 ) {
                System.out.println("Invalid Deposit");
            }else {
                balance += money;
                System.out.println("thank you");
            }
    }
    public double withDraw(double money){
        if(money <= 0){
            System.out.println("your account cannot in money so plz deposit the money");
        }else if (balance >= money){
            balance -= money;
        }else{
            money = balance;
            balance =0;

        }
        return  money;
    }

}

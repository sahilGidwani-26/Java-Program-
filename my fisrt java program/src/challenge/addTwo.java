package challenge;

import java.util.Scanner;

public class addTwo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("welcome to factorial");
        System.out.println("ENTER THE NUMBER");
        int num = input.nextInt();
        long fact = factorial(num);
        System.out.println("Factorial is: "+fact);
    }
    public static long factorial(int num){
        if(num < 2){
            return 1;
        }
        long fact = 2;
        int i = 2;
        while (i<=num){
            fact *= i;
            i++;
        }
        return fact;

    }

}

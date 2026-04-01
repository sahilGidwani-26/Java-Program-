package challenge;

import java.util.Scanner;

public class primeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        boolean prime = prime(num);
        if(prime){
            System.out.println("this is a prime no.");
        }
        else{
            System.out.println("this is not a prime no.");
        }
    }
    public static boolean prime(int num){
        int i = 2;
        while(i<num){
            if(num % i ==0){
                return false;
            }
            i++;
        }
        return true;
    }
}

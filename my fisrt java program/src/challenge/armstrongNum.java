package challenge;

import java.util.Scanner;

public class armstrongNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" enter your number");
        int num = sc.nextInt();
        boolean compare = isArmstrong(num);
        if(compare){
            System.out.println("this your no. is Armstrong number");
        }
        else{
            System.out.println("this is not Armstrong number");
        }

    }

    public static boolean isArmstrong(int num){
        int noOf = numOfDigts(num);
        int numCopy = num;
        int finalResult = 0;
        while(num >0) {
            int lastDigit = num % 10;
            num /= 10;
            finalResult += pow(lastDigit, noOf);
        }
        return finalResult == numCopy;
    }
    public static int pow(int num1, int num2){
        int result = 1;
        int i = 0;
        while (i<num2){
            result *= num1;
            i++;
        }
        return result;
}

    public static int numOfDigts(int num) {
        int digits = 0;
        while (num > 0) {
            digits++;
            num /= 10;

        }
        return digits;
    }



}

package challenge;

import java.util.Scanner;

public class palindrom {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER YOUR NUMBER");
        int num = sc.nextInt();
        boolean palindrom = palindrome(num);
        if(palindrom){
            System.out.println("your no. is palindrome");
        }else {
            System.out.println("your are not palindrome");
        }

    }
    public static boolean palindrome(int num){
        return num == reverse(num);

    }
    public static int reverse(int num){
        int newNum = 0;
        while(num>0){
            int digit = num%10;
            newNum =newNum * 10 +digit;
            num /= 10;
        }
        return newNum;
    }
}

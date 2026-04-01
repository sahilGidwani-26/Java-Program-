package challenge;

import java.util.Scanner;

public class reverseTheno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER YOUR NUMBER");
        int num = sc.nextInt();
        int reverse = reverse(num);
        System.out.println(reverse);

    }
    public static int reverse(int num){
        int newNum = 0;
        while( num >0) {
            int digit = num % 10;
            newNum = newNum * 10 + digit;
            num /= 10;
        }
        return newNum;

    }
}

package challenge;

import java.util.Scanner;

public class sumDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER YOUR NUMBER");
        int num = sc.nextInt();
        long sum = sumAdd(num);
        System.out.println(sum);
    }
    public static long sumAdd(int num){
        long sum = 0;
        int i = 1;
        while(i<=num){
            sum += i;
            i++;
        }
        return sum;
    }
}

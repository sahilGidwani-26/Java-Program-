package challenge;

import java.util.Scanner;

public class pratices2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("calculate the odd number");
        System.out.println("ENTER YOUR NUMBER");
        int num = sc.nextInt();
        int sum = oddnum(num);
        System.out.println(sum);


    }
    public static int oddnum(int num) {
        int sum = 0;
        int i = 1;
        while(i<=num){
            sum += i;
            i +=2;
        }
        return sum;
    }
}

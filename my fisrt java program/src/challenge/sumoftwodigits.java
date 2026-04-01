package challenge;

import java.util.Scanner;

public class sumoftwodigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("ENTER YOUR NUMBER");
        int num = input.nextInt();
        int sum = sumTwoDigts(num);
        System.out.println(sum);
    }
    public static int sumTwoDigts(int num){
        int sum = 0;
        while(num>0){
            sum += num % 10;
            num /= 10;


        }


        return sum;
    }
}

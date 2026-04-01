package challenge;

import java.util.Scanner;

public class fibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER YOUR NUMBER");
        int num = sc.nextInt();
        int series= fibonacci(num);
        System.out.println(series);

    }
    public static int fibonacci(int num){
        if(num<0)return 0;


        if(num == 0)return 1;

        int first = 0  , second = 1;
        while(first + second <= num){
        int third = first + second;
        System.out.print(third+" ");
        first = second;
        second = third;
        }

       return num;
    }


}

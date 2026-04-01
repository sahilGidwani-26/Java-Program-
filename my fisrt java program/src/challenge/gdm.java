package challenge;

import java.util.Scanner;

public class gdm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER YOUR FIRST NO.");
        int first = sc.nextInt();
        System.out.println("ENTER YOUR SECOND NO.");
        int second = sc.nextInt();
        int sum = gdm(first,second);
        System.out.println(sum);

    }
    public static int gdm(int first, int second){
        int sum = 1;
        int i = 2;
        int gcd = least(first,second);

        while(i<=gcd){
            if (first % i == 0 && second % i == 0) {
                sum = i;
            }
            i++;


        }
        return sum;

    }
    public static  int least(int first,int second ){
        if (first < second){
            return first;
        }
        else{
            return second;
        }
    }
}

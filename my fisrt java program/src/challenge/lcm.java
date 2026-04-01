package challenge;

import java.util.Scanner;

public class lcm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER YOUR FIRST NO.");
        int first = sc.nextInt();
        System.out.println("ENTER YOUR SECOND NO.");
        int second = sc.nextInt();
        int sum = lcmOfTwoNo(first,second);
        System.out.println(sum);
    }
    public static int lcmOfTwoNo(int first,int second){
        int i = 1;
        while(true){
            int fact = first * i;
            if(fact % second == 0 ){
                return fact;
            }
            i++;
        }

    }
}

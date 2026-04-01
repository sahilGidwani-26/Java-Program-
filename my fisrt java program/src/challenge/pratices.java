package challenge;

import java.util.Scanner;

public class pratices {
    public static void main(String[] args) {
        mupliply();

    }



        public static int mupliply() {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER YOUR NUMBER");
        int num = sc.nextInt();
        int i = 1;
        while (i <= 10) {
            System.out.println(num+ "X" +i +"="+(i+num));
            i++;



        }
        return num;


    }
}

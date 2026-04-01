package functionloops;

import java.util.Scanner;

public class functions {
    public static void main(String[] args) {
        //firstPattern();//function call-----------
        name();
        System.out.println(sumnumbers(2,5));
       // int first = value();
        //int second = value();
        //int sum = first + second;

        //System.out.println("this sum is "+ sum);

    }
    public static int sumnumbers(int a , int b){
        int sum = a+b;
        return sum;

    }


    public static void name (){
        System.out.println("ENTER THE VALUES ");
    }
    public static int value(){
        Scanner sc = new Scanner(System.in);
        int firstValue = sc.nextInt();
        return firstValue;
    }







    public static void firstPattern(){
      int row = 0;
      while(row <= 5 ){
          System.out.print("*");
          int coloumn = 0;
          while(coloumn < row){
              System.out.print(" *");
              coloumn++;
          }
          row++;
          System.out.println();
      }
    }
}
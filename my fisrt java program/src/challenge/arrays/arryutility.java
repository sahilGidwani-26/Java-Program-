package challenge.arrays;

import java.util.Scanner;

public class arryutility {
    public static int[] inputArray(){
        Scanner sc = new Scanner(System.in);
        System.out.println("plz enter the elements");
        int size = sc.nextInt();
        int [] marks = new int[size];
        for(int i = 0; i<size; i++){
            System.out.println("plz enter the no."+(i+1)+":");
            marks[i] = sc.nextInt();

        }
        return marks;
    }
    public static int[][] input2DArray(){
        Scanner sc = new Scanner(System.in);
        System.out.println("plz enter the rows");
        int row = sc.nextInt();
        System.out.println("plz enter the column");
        int column = sc.nextInt();
        int [][] marks = new int[row][column];
        for(int i = 0; i<row; i++){
            for(int j = 0; j<column; j++) {
                System.out.println("plz enter the row no." + (i + 1) + ":" + "plz enter the column no." + (j + 1) + ":");
                marks[i][j] = sc.nextInt();

            }

        }

        return marks;
    }
    public static void  display(int[] numArr){
        int i = 0;
        while(i<numArr.length) {
            System.out.print(numArr[i] + " ");
            i++;
        }
        System.out.println();
    }

}

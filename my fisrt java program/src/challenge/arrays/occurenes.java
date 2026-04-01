package challenge.arrays;

import java.util.Scanner;

public class occurenes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arrnum = arryutility.inputArray();
        System.out.println("enter the number you want to find ");
        int num = sc.nextInt();
        int occerrences = noOfoccurrences(arrnum, num);
        System.out.println(occerrences);
    }
    public static int noOfoccurrences(int []arrynum,int num){
        int occ =0;
        int i= 0;
        while(i<arrynum.length) {
            if (arrynum[i] == num) {
                occ++;
            }
            i++;
        }
        return occ;
    }




}


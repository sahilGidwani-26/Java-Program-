package challenge.arrays;

import java.util.Scanner;

public class deleted {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numArr = arryutility.inputArray();
        System.out.println("now enter your you want to delete: ");
        int num = sc.nextInt();
        int[] deleted = deleted(numArr,num);
        System.out.println("Here is you Array");
        arryutility.display(deleted);

    }
    public static int[] deleted(int[] numarr, int num){
        int occ = occurenes.noOfoccurrences(numarr,num);
        if(occ == 0){
            return numarr;
        }
        int size = numarr.length  - occ;
        int[] newArr = new int[size];
        int i =0 , j=0;
        while(i<numarr.length){
            if(numarr[i] != num){
                newArr[j] = numarr[i];
                j++;
            }
            i++;
        }
        return newArr;

    }
}

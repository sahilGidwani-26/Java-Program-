package challenge.arrays;

import java.util.Scanner;

public class search2DArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] newArr = arryutility.input2DArray();
        System.out.println("plz enter your number ");
        int num = sc.nextInt();
        boolean search = search(newArr,num);
        if(search){
            System.out.println("your number is found");
        }else{
            System.out.println("your number is not found");
        }
    }
    public static boolean search(int[][]arr,int num){
        for(int i= 0 ; i<arr.length; i++){
            for(int j= 0 ; j<arr[i].length; j++){
                if(arr[i][j] == num){
                    return true;
                }
            }
        }
        return false;
    }

}

package challenge.arrays;

public class sumAndAverge2d {
    public static void main(String[] args) {
        int [][]  newNum = arryutility.input2DArray();
        System.out.println("welcome to 2d  array");
        int sum = sum(newNum);
        System.out.println("your sum is :"+sum);
        int average = average(newNum);
        System.out.println("your average is :"+average);
    }
    public static int sum(int[][]num){
        int sum = 0;
        for(int i = 0; i< num.length; i++){
            for(int j= 0; j<num[i].length; j++){
                sum += num[i][j];
            }
        }


        return sum;
    }

    public static int average(int[][]num){
        int sum = sum(num);
        int average = 1;
        return average = sum/num.length;
    }
}

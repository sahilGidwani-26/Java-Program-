package challenge.arrays;

public class arrysNum{
    public static void main(String[] args) {
        int[] numArray = arryutility.inputArray();
        long sum = sum(numArray);
        long average = average(numArray);

        System.out.println(sum);
        System.out.println(average);



    }
    public static long sum(int[] numArray){
        int sum = 0;
        for(int i = 0; i< numArray.length; i++){
            sum += numArray[i];

        }
        return sum;


    }
    public static long average(int[] num){
        int sum = 0;
       int  average = 1;
        for(int i =0; i<num.length; i++){
            sum += num[i];
            average = sum / num.length;
        }
        return average;
    }

}
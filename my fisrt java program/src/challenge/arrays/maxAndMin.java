package challenge.arrays;

public class maxAndMin {
    public static void main(String[] args) {
      int[] numArr = arryutility.inputArray();
      int max = maxNUm(numArr);
      int min = min(numArr);
        System.out.println("this the maxmimum no.:"+max);
        System.out.println(("this is the minimum no. :"+ min));

    }
    public static int maxNUm(int[]  num){
        if(num.length==0){
            return Integer.MIN_VALUE;
        }
        int max = num[0];
        int i = 1;
        while(i<num.length){
            if(max < num[i]) {
                max = num[i];
            }
            i++;
        }
        return max;
    }
    public static int min(int[] num){
        if(num.length == 0) {
            return Integer.MIN_VALUE;
        }
        int min = num[0];
        int i = 1;
        while(i<num.length){
            if(min>num[1]){
                min = num[i];
            }
            i++;
        }
        return min;
    }
}

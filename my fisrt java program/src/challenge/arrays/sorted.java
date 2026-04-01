package challenge.arrays;

public class sorted {
    public static void main(String[] args) {
        int [] numArr = arryutility.inputArray();
        boolean increasing = increasing(numArr);
        boolean decreasing = decreasing(numArr);
        if( increasing || decreasing){
            System.out.println("your array is shorted");
        }else{
            System.out.println("your array is not sorted");
        }
    }
    public static boolean increasing(int[]num){
        int i = 1;
        while(i<num.length){
            if(num[i]<num[i-1]){
                return false;
            }
            i++;
        }
        return true;

    }
    public static boolean decreasing(int[]num){
        int i =1;
        while(i<num.length) {
            if (num[i] > num[i - 1]) {
                return false;
            }
            i++;
        }
        return true;
    }
}

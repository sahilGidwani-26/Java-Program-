package challenge.arrays;

public class reverseTheArr {
    public static void main(String[] args) {
        int[] arr = arryutility.inputArray();
        reverse(arr);
        System.out.println("your reversed array is:");
        arryutility.display(arr);

    }
    public static void reverse(int[] num){
        int i = 0;
        while(i<num.length/2){
            int swap = num[i];
            num[i]=num[(num.length-1)-i];
            num[(num.length-1) - i] = swap;
            i++;
        }
    }
}

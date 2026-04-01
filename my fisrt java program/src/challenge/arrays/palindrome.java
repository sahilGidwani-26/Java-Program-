package challenge.arrays;

public class palindrome {
    public static void main(String[] args) {
        int [] newArr = arryutility.inputArray();
        boolean num = isPalindrome(newArr);
        if(num){
            System.out.println("your array is palindrome");
        }else{
            System.out.println("your array is not palindrome");
        }


    }
    public static boolean isPalindrome(int[] num){
     int i = 0;
     while(i<num.length/2) {
         if (num[i] != num[num.length - 1 - i]) {
             return false;
         }
         i++;
     }
     return true;

    }

}

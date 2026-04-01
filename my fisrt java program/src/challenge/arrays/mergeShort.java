package challenge.arrays;

public class mergeShort {
    public static void main(String[] args) {
        int [] array1 = arryutility.inputArray();
        int [] array2 = arryutility.inputArray();
        int[] merge = merge(array1,array2);
        System.out.println("print the array");
        arryutility.display(merge);
    }
    public static int[] merge(int[]arr1,int[]arr2){
        int size = arr1.length + arr2.length;
        int[] newArr = new int[size];
        int i=0,j=0,k=0;
        while(i<arr1.length || j<arr2.length){
            if(j==arr2.length || (i<arr1.length && arr1[i] < arr2[j])){
                newArr[k] = arr1[i];
                i++;
                k++;
            }else{
            newArr[k] = arr2[j];
            k++;
            j++;
            }
        }



        return newArr;
    }
}

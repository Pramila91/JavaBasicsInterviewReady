package arrays;

public class oneDArray {

    //Types of array initialization
    //1. int[] arr = new int[5];
    public static void main(String[] args) {
        int[] arr1 = new int[5];
        arr1[0] = 1;
        arr1[1] = 2;
        arr1[2] = 3;
        arr1[3] = 4;
        arr1[4] = 5;

        for (int i = 0; i < arr1.length; i++) {
            System.out.println("Printing elements of array arr1: "+arr1[i]);
        }

        //2. int[] arr = {1,2,3,4,5};
        int[] arr2 = {1,2,3,4,5};
        for (int i = 0; i < arr2.length; i++) {
            System.out.println("Printing elements of array arr2: "+arr2[i]);
        }

        //3. int[] arr3= new int[]{1,2,3,4,5};
        int[] arr3= new int[]{1,2,3,4,5};
        for (int i = 0; i < arr3.length; i++) {
            System.out.println("Printing elements of array arr3: "+arr3[i]);
        }
    }

}

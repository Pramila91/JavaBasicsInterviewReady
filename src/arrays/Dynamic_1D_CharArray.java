package arrays;

import java.util.Scanner;

public class Dynamic_1D_CharArray {
    //Initialisation and traverse in char array using user input and try catch that handles char only input
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array for any valid char input: ");
        int size = sc.nextInt();
        char[] arr = new char[size];
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < size; i++) {
            try {
                arr[i] = sc.next().charAt(0);
            } catch (Exception e) {
                System.out.println("Invalid input");
                i--;
            }
        }
        System.out.println("The elements of the array are: ");
        for (int i = 0; i < size; i++) {
            System.out.println(arr[i]);
        }


        ////Initialisation and traverse in char array using user input and try catch that handles char only alphabet
        System.out.println("Enter the size of the array for only alpha-chars: ");
        int size1 = sc.nextInt();
        char[] arr1 = new char[size1];
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < size1; i++) {
            try {
                arr1[i] = sc.next().charAt(0);
                if (arr1[i] < 'A' || arr1[i] > 'Z' && arr1[i] < 'a' || arr1[i] > 'z') {
                    System.out.println("Invalid input");
                    i--;
                }
            } catch (Exception e) {
                System.out.println("Invalid input");
                i--;
            }
        }

        System.out.println("The elements of the array having only alpha chars are: ");
        for (int i = 0; i < arr1.length; i++) {
            System.out.println(arr1[i]);
        }

    }

}

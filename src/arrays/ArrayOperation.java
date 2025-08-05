package arrays;

public class ArrayOperation {
        //Initialise a String , Char and int Array and modify array with operations and print modified result with traverse array (using user input and try catch)
    public static void main(String[] args) {
            //Initialise a String , Char and int Array and modify array with operations and print modified result with traverse array (using user input and try catch)
            //String Array
            System.out.println("Enter the size of the array: ");
            java.util.Scanner sc = new java.util.Scanner(System.in);
            int size = sc.nextInt();
            String[] arr = new String[size];
            System.out.println("Enter the elements of the array: ");
            for (int i = 0; i < size; i++) {
                arr[i] = sc.next();
            }
            System.out.println("The elements of the array are: ");
            for (int i = 0; i < size; i++) {
                System.out.println(arr[i]);
            }
            //Char Array
            System.out.println("Enter the size of the array: ");
            size = sc.nextInt();
            char[] arr1 = new char[size];
            System.out.println("Enter the elements of the array: ");
            for (int i = 0; i < size; i++) {
                try {
                    arr1[i] = sc.next().charAt(0);
                } catch (Exception e) {
                    System.out.println("Invalid input");
                    i--;
                }
            }
            System.out.println("The elements of the array are: ");
            for (int i = 0; i < size; i++) {
                System.out.println(arr1[i]);
            }
            //Int Array
            System.out.println("Enter the size of the array: ");
            size = sc.nextInt();
            int[] arr2 = new int[size];
            System.out.println("Enter the elements of the array: ");
            for (int i = 0; i < size; i++) {
                try {
                    arr2[i] = sc.nextInt();
                } catch (Exception e) {
                    System.out.println("Invalid input");
                    i--;
                }
            }
            System.out.println("The elements of the array are: ");
            for (int i = 0; i < size; i++) {
                System.out.println(arr2[i]);
            }


            //int array operations
            System.out.println("Enter the size of the array: ");
            size = sc.nextInt();
            int[] arr3 = new int[size];
            System.out.println("Enter the elements of the array: ");
            for (int i = 0; i < size; i++) {
                try {
                    arr3[i] = sc.nextInt();
                } catch (Exception e) {
                    System.out.println("Invalid input");
                    i--;
                }
            }
            System.out.println("The elements of the array are: ");
            for (int i = 0; i < size; i++) {
                System.out.println(arr3[i]);
            }
            System.out.println("Enter the element to be searched: ");
            int element = sc.nextInt();
            for (int i = 0; i < size; i++) {
                if (arr3[i] == element) {
                    System.out.println("Element found at index " + i);
                }
            }
            System.out.println("Enter the element to be inserted: ");
            element = sc.nextInt();
            System.out.println("Enter the index at which the element is to be inserted: ");
            int index = sc.nextInt();
            for (int i = size - 1; i > index; i--) {
                arr3[i] = arr3[i - 1];
            }
            arr3[index] = element;
            System.out.println("The elements of the array are: ");
            for (int i = 0; i < size; i++) {
                System.out.println(arr3[i]);
            }
            //
            System.out.println("Enter the element to be deleted: ");
            element = sc.nextInt();
            for (int i = 0; i < size; i++) {
                if (arr3[i] == element) {
                    for (int j = i; j < size - 1; j++) {
                        arr3[j] = arr3[j + 1];
                    }
                    size--;
                    break;
                }
            }
            System.out.println("The elements of the array are: ");
            for (int i = 0; i < size; i++) {
                System.out.println(arr3[i]);
            }


            //String array operations
            System.out.println("Enter the size of the array: ");
            size = sc.nextInt();
            String[] arr4 = new String[size];
            System.out.println("Enter the elements of the array: ");
            for (int i = 0; i < size; i++) {
                arr4[i] = sc.next();
            }
            System.out.println("The elements of the array are: ");
            for (int i = 0; i < size; i++) {
                System.out.println(arr4[i]);
            }
            System.out.println("Enter the element to be searched: ");
            String element1 = sc.next();
            for (int i = 0; i < size; i++) {
                if (arr4[i].equals(element1)) {
                    System.out.println("Element found at index " + i);
                }
            }
            System.out.println("Enter the element to be inserted: ");
            element1 = sc.next();
            System.out.println("Enter the index at which the element is to be inserted: ");
            int index1 = sc.nextInt();
            for (int i = size - 1; i > index1; i--) {
                arr4[i] = arr4[i - 1];
            }
            arr4[index1] = element1;
            System.out.println("The elements of the array are: ");
            for (int i = 0; i < size; i++) {
                System.out.println(arr4[i]);
            }
            //
            System.out.println("Enter the element to be deleted: ");
            element1 = sc.next();
            for (int i = 0; i < size; i++) {
                if (arr4[i].equals(element1)) {
                    for (int j = i; j < size - 1; j++) {
                        arr4[j] = arr4[j + 1];
                    }
                    size--;
                    break;
                }
            }
            System.out.println("The elements of the array are: ");
            for (int i = 0; i < size; i++) {
                System.out.println(arr4[i]);
            }
            //char array operations
            System.out.println("Enter the size of the array: ");
            size = sc.nextInt();
            char[] arr5 = new char[size];
            System.out.println("Enter the elements of the array: ");
            for (int i = 0; i < size; i++) {
                try {
                    arr5[i] = sc.next().charAt(0);
                } catch (Exception e) {
                    System.out.println("Invalid input");
                    i--;
                }
            }
            System.out.println("The elements of the array are: ");
            for (int i = 0; i < size; i++) {
                System.out.println(arr5[i]);
            }
            System.out.println("Enter the element to be searched: ");
            char element2 = sc.next().charAt(0);
            for (int i = 0; i < size; i++) {
                if (arr5[i] == element2) {
                    System.out.println("Element found at index " + i);
                }
            }
            System.out.println("Enter the element to be inserted: ");
            element2 = sc.next().charAt(0);
            System.out.println("Enter the index at which the element is to be inserted: ");
            int index2 = sc.nextInt();
            for (int i = size - 1; i > index2; i--) {
                arr5[i] = arr5[i - 1];
            }
            arr5[index2] = element2;
            System.out.println("The elements of the array are: ");
            for (int i = 0; i < size; i++) {
                System.out.println(arr5[i]);
            }
            //
            System.out.println("Enter the element to be deleted: ");
            element2 = sc.next().charAt(0);
            for (int i = 0; i < size; i++) {
                if (arr5[i] == element2) {
                    for (int j = i; j < size - 1; j++) {
                        arr5[j] = arr5[j + 1];
                    }
                    size--;
                    break;
                }
            }
            System.out.println("The elements of the array are: ");
            for (int i = 0; i < size; i++) {
                System.out.println(arr5[i]);
            }

            //Advance array operations in integer array sorting, first generate a random 6 integer size array, than sort
            System.out.println("Enter the size of the array: ");
            size = sc.nextInt();
            int[] arr6 = new int[size];
            System.out.println("Enter the elements of the array: ");
            for (int i = 0; i < size; i++) {
                try {
                    arr6[i] = sc.nextInt();
                } catch (Exception e) {
                    System.out.println("Invalid input");
                    i--;
                }
            }
            System.out.println("The elements of the array are: ");
            for (int i = 0; i < size; i++) {
                System.out.println(arr6[i]);
            }
            System.out.println("The sorted array is: ");
            for (int i = 0; i < size; i++) {
                for (int j = i + 1; j < size; j++) {
                    if (arr6[i] > arr6[j]) {
                        int temp = arr6[i];
                        arr6[i] = arr6[j];
                        arr6[j] = temp;
                    }
                }
            }
            for (int i = 0; i < size; i++) {
                System.out.println(arr6[i]);
            }
            //Sort arr6 using insetion sort , bubble sort and merge sort









        }


}

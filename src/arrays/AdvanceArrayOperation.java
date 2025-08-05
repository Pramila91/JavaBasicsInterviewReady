package arrays;

public class AdvanceArrayOperation {
    // Sort a given array of 8 elements using insetion sort , bubble sort and merge sort
    public static void main(String[] args) {
        int[] arr = { 5, 3, 2, 1, 4, 6, 7, 8 };
        int[] arr1 = { 5, 3, 2, 1, 4, 6, 7, 8 };
        int[] arr2 = { 5, 3, 2, 1, 4, 6, 7, 8 };
        System.out.println("Insertion Sort");
        insertionSort(arr);
        System.out.println("Bubble Sort");
        bubbleSort(arr1);
        System.out.println("Merge Sort");
        mergeSort(arr2, 0, arr2.length - 1);
        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + " ");
        }
    }

    private static void mergeSort(int[] arr2, int i, int i1) {
        //implement code of mergeSort(arr2, 0, arr2.length - 1)
        if (i < i1) {
            int mid = (i + i1) / 2;
            mergeSort(arr2, i, mid);
            mergeSort(arr2, mid + 1, i1);
            merge(arr2, i, mid, i1); //
        }
    }

    //merge(arr2, i, mid, i1)
    private static void merge(int[] arr2, int i, int mid, int i1) {
        int[] temp = new int[arr2.length];
        int j = mid + 1;
        int k = i;
        int l = i;
        while (l <= mid && j <= i1) {
            if (arr2[l] < arr2[j]) {
                temp[k] = arr2[l];
                l++;
            } else {
                temp[k] = arr2[j];
                j++;
            }
            k++;
        }
        while (l <= mid) {
            temp[k] = arr2[l];
            l++;
            k++;
        }
        while (j <= i1) {
            temp[k] = arr2[j];
            j++;
            k++;
        }
        for (int m = i; m <= i1; m++) {
            arr2[m] = temp[m];
        }
    }

    private static void bubbleSort(int[] arr1) {
        //bubbleSort with bubbleSort(arr1)
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr1.length - i - 1; j++) {
                if (arr1[j] > arr1[j + 1]) {
                    int temp = arr1[j];
                    arr1[j] = arr1[j + 1];
                    arr1[j + 1] = temp;
                }
            }
        }
    }

    private static void insertionSort(int[] arr) {
        //insertion sort of code insertionSort(arr)
        for (int i = 1; i < arr.length; i++) {
            int j = i;
            while (j > 0 && arr[j - 1] > arr[j]) {
                int temp = arr[j];
                arr[j] = arr[j - 1];
                arr[j - 1] = temp;
                j--;
            }
        }
    }
}

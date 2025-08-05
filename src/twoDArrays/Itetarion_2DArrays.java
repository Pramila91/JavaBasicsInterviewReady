package twoDArrays;

public class Itetarion_2DArrays {
    //Program to iterate in 2D arrays
    public static void main(String[] args) {
        // Declare and initialize a 2D array
        int[][] arr = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};

        // Iterate over the rows of the 2D array
        for (int i = 0; i < arr.length; i++) {
            // Iterate over the columns of the current row
            for (int j = 0; j < arr[i].length; j++) {
                // Print the current element
                System.out.print(arr[i][j] + " ");
            }
            // Move to the next line after printing all elements of the current row
            System.out.println();
        }



        //2.a Interview Related Pyramid examples
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        //2.b Interview Related Pyramid examples
        int n1 = 4;
        for (int i = n1; i>0; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        //2.c Interview  Pyramid
        int n2 = 4;
        for (int i = 1; i <= n2; i++) {
            for (int j = 1; j <= n2 - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= i; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    //Interview Pyramid with A B C D E
        int n3 = 5;
        char ch = 'A';
        for (int i = 1; i <= n3; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(ch++ + " ");
            }
            System.out.println();
        }




    }
}

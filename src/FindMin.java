package src;

import java.util.Arrays;
import java.util.Scanner;

public class FindMin {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Input number of elements of the outer array: ");
        int row = sc.nextInt();

        System.out.print("Input number of elements of the inner array:  ");
        int col = sc.nextInt();

        int[][] arr = new int[row][col];


        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print("Input value for position: [" + i + ", " + j + "]: ");
                arr[i][j] = sc.nextInt();

            }
        }
        int min = arr[0][0];

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (min < arr[i][j]) {
                    min = arr[i][j];
                }
            }
        }


        System.out.println("Created array: " + Arrays.deepToString(arr));
        System.out.println("Min value: " + min);

    }
}

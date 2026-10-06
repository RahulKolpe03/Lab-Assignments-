package org.rahul;

import java.util.Scanner;

public class MoveZeroes {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");

        for (int temp = 0; temp < n; temp++) {
            arr[temp] = sc.nextInt();
        }

        int position = 0;

        // Move all non-zero elements to the front
        for (int temp = 0; temp < arr.length; temp++) {

            if (arr[temp] != 0) {
                arr[position] = arr[temp];
                position++;
            }
        }

        // Fill remaining positions with zero
        while (position < arr.length) {
            arr[position] = 0;
            position++;
        }

        System.out.println("Array after moving zeros to the end:");

        for (int temp = 0; temp < arr.length; temp++) {
            System.out.print(arr[temp] + " ");
        }

        sc.close();
    }
}
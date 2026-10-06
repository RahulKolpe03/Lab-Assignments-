package org.rahul;

import java.util.Scanner;

public class SecondLargest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");

        for (int temp = 0; temp < n; temp++) {
            arr[temp] = sc.nextInt();
        }

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int temp = 0; temp < arr.length; temp++) {

            if (arr[temp] > largest) {

                secondLargest = largest;
                largest = arr[temp];

            } else if (arr[temp] != largest && arr[temp] > secondLargest) {

                secondLargest = arr[temp];
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {

            System.out.println("Second largest element does not exist.");

        } else {

            System.out.println("Second Largest = " + secondLargest);
        }

        sc.close();
    }
}
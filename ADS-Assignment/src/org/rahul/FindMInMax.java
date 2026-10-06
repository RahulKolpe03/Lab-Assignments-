package org.rahul;
import java.util.Scanner;

public class FindMInMax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Enter the size of array: ");
	        int n = sc.nextInt();

	        int[] arr = new int[n];

	        System.out.println("Enter " + n + " elements:");

	        for (int temp = 0; temp < n; temp++) {
	            arr[temp] = sc.nextInt();
	        }

	        int maximum = arr[0];
	        int minimum = arr[0];

	        for (int temp = 1; temp < arr.length; temp++) {

	            if (arr[temp] > maximum) {
	                maximum = arr[temp];
	            }

	            if (arr[temp] < minimum) {
	                minimum = arr[temp];
	            }
	        }

	        System.out.println("Maximum = " + maximum);
	        System.out.println("Minimum = " + minimum);

	        sc.close();
	    

	}

}

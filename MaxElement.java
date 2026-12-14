import java.util.Scanner;
public class MaxElement {
    public static void main(String [] args){
        Scanner sc = new Scanner (System.in);
        System.out.print("enetr the size ");
        int n = sc.nextInt();

        int arr[]= new int[n];

        System.out.print("Element of the array");
        for (int i = 0; i<n; i++){
            arr[i]= sc.nextInt();
        }

        int max = arr[0];

        for (int i =0 ;i<n; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        System.out.print("Largest element " + max);
        sc.close();
    }
}

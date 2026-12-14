import java.util.Scanner;
public class Mergearr {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Size of first array");
        int n1 = sc.nextInt();

        int arr1[]= new int[n1];

        System.out.println("enter the element of first array");
        for (int i = 0; i<n1;i++){
            arr1[i]= sc.nextInt();
        }

         System.out.println("Enter Size of second array");
        int n2 = sc.nextInt();

        int arr2[]= new int[n2];

        System.out.println("enter the element of second  array");
        for (int i = 0; i<n2;i++){
            arr2[i]= sc.nextInt();
        }

       // System.out.println("Merged array is :");
        int mergearr[]= new int[n1 + n2];

        for (int i = 0; i<n1; i++){
            mergearr[i]= arr1[i];
        }
        for (int i = 0; i<n2;i++){
            mergearr[n1 +i]= arr2[i];
        }

        System.out.print("Merge array ");

        for (int i = 0; i<mergearr.length;i++){
            System.out.print(mergearr[i]);
        }

        sc.close();
    }
    
}

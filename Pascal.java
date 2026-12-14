import java.util.Scanner;
public class Pascal{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the nnumber of the row");
        int row = sc.nextInt();

        for (int i = 0;i<row;i++){
            
            for (int j= 0 ; j< row - i;j++){
                System.out.print(" ");
            }

            int number = 1;

         for (int j = 0; j <= i; j++) {

                System.out.print(number + " ");

                number = number * (i - j) / (j + 1);
            }
             System.out.println();
        }

       

        sc.close();
        

    }
}
import java.util.Scanner;
public class Armstrongnum{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number");
        int num = sc.nextInt();

        int original = num;
        int temp = num;
        int digits = 0;
        int sum = 0;

        while (temp> 0){
            digits++;
            temp = temp / 10;
        }
        temp = num;

         while (temp > 0) {

            int remainder = temp % 10;

            sum += (int) Math.pow(remainder, digits);

            temp = temp / 10;
        }

        if (sum == original) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }

        sc.close();
    }
}
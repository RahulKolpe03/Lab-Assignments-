
import java.util.Scanner;

public class DecimalToBinary {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a decimal number:");
        int num = sc.nextInt();

        int temp = num;
        String binary = "";

        if (temp == 0) {
            binary = "0";
        } else {
            while (temp > 0) {

                int remainder = temp % 2;

                binary = remainder + binary;

                temp = temp / 2;
            }
        }

        System.out.println("Binary number: " + binary);

        sc.close();
    }
}

import java.util.Scanner;

public class PrimeRange {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter starting number:");
        int start = sc.nextInt();

        System.out.println("Enter ending number:");
        int end = sc.nextInt();

        System.out.println("Prime numbers:");

        for (int num = start; num <= end; num++) {

            boolean isPrime = true;

            if (num <= 1) {
                isPrime = false;
            } else {

                for (int i = 2; i <= num / 2; i++) {

                    if (num % i == 0) {
                        isPrime = false;
                        break;
                    }
                }
            }

            if (isPrime) {
                System.out.print(num + " ");
            }
        }

        sc.close();
    }
}

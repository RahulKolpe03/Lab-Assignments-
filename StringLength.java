
import java.util.Scanner;

public class StringLength {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = sc.nextLine();

        char[] chars = str.toCharArray();

        int count = 0;

        for (char ch : chars) {
            count++;
        }

        System.out.println("Length of string: " + count);

        sc.close();
    }
}

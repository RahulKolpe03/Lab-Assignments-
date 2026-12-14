import java.util.Scanner;
public class CountInt {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number");
        int num = sc.nextInt();

        int count = 0;

        if (num == 0 ){
            count = 1;
        }else{
            num = Math.abs(num);
            while (num > 0){
                count++;

                num = num / 10;
            }
        }
        System.out.println("Tzotal count " +count);

        sc.close();
    }
    
}

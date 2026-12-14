import java .util.*;
public class Primenum {
    public static void main(String []args){

        Scanner sc = new Scanner (System.in);

        System.out.println("Enter the number");
        int n = sc.nextInt();


        boolean isPrime= true;
        if (n<= 1){
            isPrime = false;
        }else {
            for (int i = 2;i<= n/2;i++){
                if (n % i == 0){
                    isPrime = false;
                    break;
                }
            }
        }
        if(isPrime){
            System.out.print("Number is Prime");

        }else {
            System.out.println("Number is not prime");
        }

        sc.close ();


    }
    
}

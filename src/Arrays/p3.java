package Arrays;

import java.util.Scanner;

public class p3
{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number : ");
        int n = sc.nextInt();

        if (n == 1){
            System.out.println("One is a prime prime number!");

        }else {

            boolean isPrime = true;

            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.println("The number is prime!");
            } else {
                System.out.println("The number is not a prime one!");
            }
        }
    }

}

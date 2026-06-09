package Hashmap;

import java.util.Scanner;

public class p10
{
    static int SumOfDigits(int n){
        int sum = 0;

        while (n!=0){
            int ld= n%10;
            sum = ld + sum;
            n = n/10;
        }
        return sum;
    }

    static int Reverse(int n){
        int reverse = 0;

        while (n!=0){
            int ld = n%10;
            reverse = reverse*10 + ld;
            n = n/10;
        }
        return reverse;
    }

    static int factorial(int n){

        int fact = 1;

        for (int i = 1;i<=n;i++){
            fact = fact*i;
        }
        return fact;
    }

    static boolean isPlaindrome(int n){
        int temp= n;

        int rev = 0;
        while (n!=0){
            int ld = n%10;
            rev = rev*10+ld;
            n=n/10;
        }
      return rev == temp;
    }

    static boolean isPrime(int n){

        if (n == 0 || n==1 ) return false;

        for (int i = 2;i<n;i++){
            if (n%i == 0){
                return false;
            }
        }
        return true;
    }

    static void printPrimeTillN(int n){
        for (int i = 0;i<=n;i++){
            if (isPrime(i)){
                System.out.print(i + " ");
            }
        }
    }



    static int nthFibonnaci(int n){
        if (n == 0) return 0;
        if (n==1) return 1;

        int a = 0;
        int b = 1;

        for (int i = 2;i<=n;i++){
            int next = a+b;
            a = b;
            b = next;
        }
        return b;
    }

    static void printFibbonnci(int n){
        int a = 0;
        int b = 1;

        for (int i = 1;i<=n;i++){
            System.out.print(a + " ");
            int next = a+b;
            a = b;
            b = next;
        }
    }

    static int reverseNumber(int n){
        int rev = 0;
        while(n!=0){
            int ld = n%10;
            rev = rev*10+ld;
            n = n/10;
        }
        return rev;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number : ");
        int n = sc.nextInt();

        System.out.println();
        printPrimeTillN(n);


    }
}

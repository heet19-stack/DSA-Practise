package Arrays;

import java.util.Scanner;

public class p4
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //printing prime numbers till n

        System.out.print("Enter the number : ");
        int n = sc.nextInt();

        for (int i = 2;i<n;i++){
            if (n%i == 0){
               continue;
            }
            System.out.println(i + " ");

        }
    }
}

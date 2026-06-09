package Arrays;

import java.util.Scanner;

public class p2
{
//    public static int[] reverse(int arr[]){
//
//    }

    public static void main(String[] args) {
        p1 p = new p1();

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array : ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        p.get(arr);
        p.print(arr);

    }
}

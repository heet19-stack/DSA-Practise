package Arrays;

import java.util.Scanner;

public class p26
{
    public static int[] prefixSumArray(int arr[]){
        int pref[] = new int[arr.length];

        pref[0] = arr[0];

        for (int i = 1;i<arr.length;i++){
            pref[i] = pref[i-1] + arr[i];
        }
        return pref;
    }

    public static int[] prefixSum2(int arr[]){
        for (int i = 1;i<arr.length;i++){
            arr[i] = arr[i-1] + arr[i];
        }
        return arr;
    }

    public static void main(String[] args) {
        p1 p = new p1();

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array : ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        p.get(arr);
        p.print(arr);

        System.out.println();

        prefixSum2(arr);
        p.print(arr);

    }
}

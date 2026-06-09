package Arrays;

import java.util.Scanner;

public class p7
{
    public static int smallestNumber(int arr[]){
        int small = 0;

        for (int i = 0;i<arr.length;i++){
            for (int j = i+1;i<arr.length;j++){
                if (arr[j]<arr[i]){
                    small = arr[i];
                }
            }
        }
        return small;
    }

    public static void main(String[] args) {
        p1 p = new p1();

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of an array : ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        p.get(arr);
        p.print(arr);

        System.out.println();

        System.out.print("Smallest number : " + smallestNumber(arr));

    }
}

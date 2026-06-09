package Arrays;

import java.util.Scanner;

public class p10
{
    public static int firstRepeat(int arr[]){


        for (int i = 0;i<arr.length;i++){
            for (int j = i+1;j<arr.length;j++){
                if (arr[i] == arr[j]){
                    return  arr[i];
                }
            }

        }
        return -1;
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

        System.out.print("First repeat number : " + firstRepeat(arr));

    }
}

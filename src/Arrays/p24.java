package Arrays;

import java.util.Scanner;

public class p24
{
    static void get(int arr[]){
        Scanner sc = new Scanner(System.in);

        for (int i = 0;i<arr.length;i++){
            System.out.print("Enter element "+i+" : ");
            arr[i] = sc.nextInt();
        }
    }

    static void print(int arr[]){
        System.out.println();
        for (int i = 0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    static void moveAllZeroes(int arr[]){

        int j = 0;
        for (int i = 0;i<arr.length;i++){
           if (arr[i]!=0){
               int temp = arr[i];
               arr[i] = arr[j];
               arr[j] = temp;

               j++;
           }

        }
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array : ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        get(arr);
        print(arr);

        moveAllZeroes(arr);

        print(arr);

    }
}

package Arrays;

import java.util.Scanner;

public class p9
{
    public static int Highest(int arr[]){
        int max = 0;

        for (int i = 0;i<arr.length;i++){
            if (max<arr[i]){
                max = arr[i];
            }
        }
        int small = Integer.MAX_VALUE;

        for (int i = 0;i<arr.length;i++){
            if (arr[i]<small){
                small = arr[i];
            }
        }
        return max;
    }
    public static int secondHighest(int arr[]){
        int max = Highest(arr);

        for (int i = 0;i<arr.length;i++){
            if (arr[i] == max){
                arr[i] = -1;
            }
        }
        int secondHighest = Highest(arr);
       return secondHighest;
    }
    public static int smallest(int arr[]){
        int small = Integer.MAX_VALUE;
        for (int i = 0;i<arr.length;i++) {
            if (arr[i] < small){
                small = arr[i];
            }
        }
        return small;
    }
    public static int secondSmallest(int arr[]){
        int small = smallest(arr);

        for (int i = 0;i<arr.length;i++){
            if (arr[i] == small){
                arr[i] = Integer.MAX_VALUE;
            }
        }
        int secondSmallest = smallest(arr);
        return secondSmallest;
    }
    static int[] smallestandHighest(int arr[]){
        int Arr[] = new int[2];

        int small = smallest(arr);
        int highest = Highest(arr);

         Arr[0] = small;
        Arr[1] = highest;

        return Arr;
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

        int Arr[] = smallestandHighest(arr);
        p.print(Arr);

    }
}

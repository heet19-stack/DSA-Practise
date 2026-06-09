package Arrays;

import java.util.Scanner;

public class p23
{

    static int even(int arr[]){
        int even = 0;
        for (int i = 0;i<arr.length;i++){
            if (arr[i]%2 == 0){
                even++;
            }
        }
        return even;
    }

    static int odd(int arr[]){
        int odd = 0;
        for (int i = 0;i<arr.length;i++){
            if (arr[i]%2!=0){
                odd++;
            }
        }
        return odd;
    }

    static void reverse(int arr[]){
        int i = 0;
        int j = arr.length-1;

        while (i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            i++;
            j--;
        }
        System.out.println();
        for (int z = 0;z<arr.length;z++){
            System.out.print(arr[z] + " ");
        }
    }

    static int smallest(int arr[]){
        int small = Integer.MAX_VALUE;

        for (int i = 0;i<arr.length;i++){
            if (arr[i]<small){
                small = arr[i];
            }
        }
        return small;
    }

    static int highest(int arr[]){
        int max = Integer.MIN_VALUE;

        for (int i = 0;i<arr.length;i++){
            if (arr[i]>max){
                max = arr[i];
            }
        }
        return max;
    }

    static int secondHighest(int arr[]){
        int max = highest(arr);
        int secondMax = Integer.MIN_VALUE;

        for (int i = 0;i<arr.length;i++){
            if (arr[i]>secondMax && arr[i]!=max){
                secondMax = arr[i];
            }
        }
        return secondMax;
    }

    static int secondSmallest(int arr[])
    {
        int smallest = smallest(arr);
        int secondSamllest = Integer.MAX_VALUE;

        for (int i = 0;i<arr.length;i++)
        {
            if (arr[i]<secondSamllest && arr[i]!=smallest)
            {
                secondSamllest = arr[i];
            }
        }
        return secondSamllest;
    }

    static boolean isSorted(int arr[]){
        for (int i = 0;i<arr.length-1;i++){
            if (arr[i+1]<arr[i]){
                return false;
            }
        }
        return true;
    }

    static int sum(int arr[]){
        int sum = 0;

        for (int i = 0;i<arr.length;i++){
            sum = arr[i] + sum;
        }
        return sum;
    }

    static int average(int arr[]){
        int sum = sum(arr);
        int average = sum / arr.length;

        return average;
    }

    static boolean linearSearch(int target,int arr[]){
        for (int i = 0;i<arr.length;i++){
            if (arr[i] == target){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        p1 p = new p1();

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array : ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        p.get(arr);
        p.print(arr);

        System.out.println();

        System.out.println("Sum of the array : " + sum(arr));
        System.out.println("Average of the array : " + average(arr));

    }
}

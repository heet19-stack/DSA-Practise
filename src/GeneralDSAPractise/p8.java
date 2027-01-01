package GeneralDSAPractise;

import java.util.Arrays;
import java.util.Scanner;

public class p8
{
    public static void get(int arr[]){
        Scanner sc = new Scanner(System.in);
        for (int i =0;i<arr.length;i++){
            System.out.print("Enter " + i +" element : ");
            arr[i] = sc.nextInt();
        }
    }
    public static void print(int arr[]){
        for (int i = 0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
    }

    public static int lowestIndex(int arr[]){
        int lowest = Integer.MAX_VALUE;

        int index = 0;

        for (int i = 0;i<arr.length;i++){
            if (arr[i]<lowest){
                lowest = arr[i];
                index = i;
            }
        }
        return index;
    }

    public static int lowest(int arr[]){
        int lowest = Integer.MAX_VALUE;



        for (int i = 0;i<arr.length;i++){
            if (arr[i]<lowest){
                lowest = arr[i];

            }
        }
        return lowest;
    }

    public static int highest(int arr[],int st,int end){
        int mx = Integer.MIN_VALUE;
        for (int i = st;i<end;i++){
            if (mx<arr[i]){
                mx = arr[i];
            }
        }
        return mx;
    }

    public static int maximumProfit(int arr[]){
        int buy = lowestIndex(arr);

        int end = arr.length-1;
        int profit = 0;
        while (buy<end){
            int highest = highest(arr,buy,end);
             profit = highest - buy;
        }
        return profit;

    }

    public static int maximumProfit2(int arr[]){
        int buy = lowestIndex(arr);

        int end = arr.length-1;

        int lowest = lowest(arr);
       int high =  highest(arr,buy,end);
       int profit = high - lowest;
        return profit;

    }


    public static int maximumProfitCorrect(int arr[]) {

        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] < minPrice) {
                minPrice = arr[i];
            }

            int profit = arr[i] - minPrice;

            if (profit > maxProfit) {
                maxProfit = profit;
            }
        }

        return maxProfit;
    }

    public static double sum(int arr[],int st,int end){
        double sum = 0;

        for (int i = st;i<=end;i++){
            sum = sum + arr[i];
        }
        return sum;
    }

    public static double maximumAverageSubArray(int arr[], int k) {

        int st = 0;
        int end = k - 1;

        double maxAverage = Double.NEGATIVE_INFINITY;

        while (end < arr.length) {

            double sum = sum(arr, st, end);
            double average = sum / k;

            if (average > maxAverage) {
                maxAverage = average;
            }

            st++;
            end++;
        }

        return maxAverage;
    }

    public static int[] twoSum(int arr[],int target){

        Arrays.sort(arr);

        int left = 0;
        int right = arr.length-1;
     while (left<right){
         if (arr[left] + arr[right] == target){
             return new int[]{arr[left],arr[right]};
         }
         if (arr[left]+arr[right]<target)
                // 3 5 6 7 10 13 , t =23
                left++;
         else
             right--;

     }
     return null;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array : ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        get(arr);
        System.out.println();
        print(arr);
        System.out.println();


    }
}

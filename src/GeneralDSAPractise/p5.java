package GeneralDSAPractise;

import java.util.Scanner;

public class p5
{
   static Scanner sc = new Scanner(System.in);

    static public void getArray(int arr[]){
            for (int i = 0;i<arr.length;i++){
                System.out.print("Enter " + i + " element : ");
                arr[i] = sc.nextInt();
            }
    }

    static public void printArr(int arr[]){
        for (int i = 0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
    }

    static public void rev(int arr[]){
     int left = 0;
     int right = arr.length-1;

     while (left<right){
         int temp = arr[left];
         arr[left] = arr[right];
         arr[right] = temp;

         left++;
         right--;
     }
    }

    static public int max(int arr[]){
        int max = Integer.MIN_VALUE;

        for (int i = 0;i<arr.length;i++){
            if (arr[i]>max){
                max = arr[i];
            }
        }
        return max;
    }

    static public int secondHighest(int arr[]){
        int max = max(arr);
        int secondMax = Integer.MIN_VALUE;

        for (int i = 0;i<arr.length;i++){
            if (arr[i]>secondMax && arr[i]!=max){
                secondMax = arr[i];
            }
        }
        return secondMax;
    }

    static boolean isSorted(int arr[]){
        for (int i = 0;i<arr.length-1;i++){
            if (arr[i]<arr[i+1]) return true;               // mistake 1 : not able to think the logic of if else
        }                                                   // mistake 2 : not able to handle the exception
        return false;
    }

    static boolean isSortedWrong(int arr[]){
        for (int i = 0;i<arr.length-1;i++){
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return false;
    }

    static boolean isSortedSol(int arr[]) {
        // An empty array or single element array is always sorted
        if (arr == null || arr.length <= 1) {
            return true;
        }

        // Stop at arr.length - 1 so i + 1 never goes out of bounds
        for (int i = 0; i < arr.length - 1; i++) {
            // If we find an element greater than the next one, it's unsorted
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }

        // If the loop finishes without returning false, the array is sorted
        return true;
    }

    public static boolean isSorted2(int arr[]){
        for (int i = 1;i<arr.length-1;i++){
            if (arr[i]>arr[i+1]) return false;
        }
        return true;
    }

    public static int[] reversedArray(int arr[]){
        int left = 0;
        int right = arr.length - 1;

        while(left<right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
        return arr;
    }

    public static boolean isEqual(int arr1[],int arr2[]){
        int j = 0;
        for (int i = 0;i<arr1.length;i++){
            if (arr1[i]!=arr2[j]) return false;
            j++;
        }
        return true;
    }

    public static boolean isArrayPalindrome(int arr[]){
        int temp[] = arr.clone();
        reversedArray(temp);
        return isEqual(arr,temp);
    }



    public static int maximum(int arr[],int st,int end){
        int max = Integer.MIN_VALUE;
        for (int i = st;i<=end;i++){
            if (arr[i]>max){
                max = arr[i];
            }
        }
        return max;
    }

    public static int[] slidingWindow(int arr[],int k){
        int ans[] = new int[arr.length-k+1];
        int st = 0;
        int end = k-1;

        while (end < arr.length){
                int mx = maximum(arr,st,end);
                ans[st] = mx;

                st++;
                end++;
        }

        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array : ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        getArray(arr);
        printArr(arr);

        System.out.println(isArrayPalindrome(arr));
    }
}
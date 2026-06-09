package Arrays;
import Arrays.p1;

import java.util.Scanner;

public class p11
{
    public static int[] reverse(int arr[]){

        int n = arr.length;;
        int ans[] = new int[n];
        int j = 0;


       for (int i = n-1;i>=0;i--){
           ans[j++] = arr[i];
       }

       return ans;
    }
    public static void swap(int arr[],int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static int[] reverseTwoPointers(int arr[]){
        int i = 0,j= arr.length-1;

        while (i<j){
            swap(arr,i,j);
            i++;
            j--;
        }
        return arr;
    }

    public static int[] rotate(int arr[],int k){
        int n = arr.length;
        k = k%n;
        int ans[] = new int[n];
        int j = 0;

        for (int  i  = n-k;i<n;i++){
            ans[j++] = arr[i];
        }
        for (int i = 0;i<n-k;i++){
            ans[j++] = arr[i];
        }
        return ans;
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

        reverse(arr);
        int ans[] = reverse(arr);
        p.print(ans);
    }
}
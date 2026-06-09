package Arrays;

import java.util.Scanner;

public class p5
{
    static public int targetSum(int arr[],int target){
        int ans = 0;

        for (int i = 0;i<arr.length;i++){
            for (int j = i+1;j<arr.length;j++){
                if (arr[i] + arr[j] == target){
                    ans++;
                }
            }
        }
        return ans;
    }
    static public int triplets(int arr[],int triplet){
        int ans = 0;

        for (int i = 0;i<arr.length;i++){
            for (int j = i+1;j<arr.length;j++){
               for (int k = j+1;k< arr.length;k++){
                   if (arr[i]+arr[j]+arr[k] == triplet){
                       ans++;
                   }
               }
            }

        }
        return ans;
    }


    public static void main(String[] args) {
        p1 p = new p1();

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array : ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        p.get(arr);
        p.print(arr);

        System.out.println("Enter the target : ");
        int target = sc.nextInt();

//        System.out.println("Target sum : " + targetSum(arr,target));

        System.out.println("Target sum : " + triplets(arr,target));

    }
}

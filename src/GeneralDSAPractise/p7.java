package GeneralDSAPractise;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import static GeneralDSAPractise.p2.sc;

public class p7
{
    static void get(int arr[]){
        for (int i = 0;i<arr.length;i++){
            System.out.print("Enter " + i + " element : ");
            arr[i] = sc.nextInt();
        }
    }
    static void print(int arr[]){
        for (int i = 0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    static int sum(int arr[],int st,int end){
        int sum = 0;
        for (int i = 0;i<=end;i++){
            sum = arr[i] + sum;
        }
        return sum;
    }

    static int[] slidingWindow2(int arr[],int k){
        int st = 0;
        int end = k-1;

        int ans[] = new int[arr.length-k+1];

        while (end< arr.length){
            int sum = sum(arr,st,end);
            ans[st] = sum;

            st++;
            end++;
        }
        return ans;
    }

    public static HashMap<Integer,Integer> getHashMap(int arr[]){

        HashMap<Integer,Integer> map = new HashMap<>();

        int index = 0;

        for (int i = 0;i<arr.length;i++){
            map.put(arr[i],index);
            index++;
        }

        return map;
    }

    public static int[] twoSumII(int arr[], int target){
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int i = 0;i<arr.length;i++){
            int need = target - arr[i];

            if (map.containsKey(need)){

                return new int[]{map.get(need)+1,i+1};
            }else {
                map.put(arr[i],i);
            }
        }
        return new int[]{};
    }

    public static int[] twoSumTwoPointers(int arr[],int target){
        int left = 0;
        int right = arr.length - 1;

        while (left<right){
            int sum = arr[left] + arr[right];

           if (sum == target){
               return new int[]{left+1,right+1};
           } else if (sum>target){
                right--;
           }else {
                left++;
           }
        }
        return new int[]{};
    }

    public static boolean isDuplicate(int arr[]){
        HashMap<Integer,Integer> map = frequencyHashMap(arr);

        for (Integer frequency : map.values()){
            if (frequency>1){
                return true;
            }
        }
        return false;
    }

    public static HashMap<Integer,Integer> frequencyHashMap(int arr[]){
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int i  = 0;i<arr.length;i++){
            if (map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }
            else{
                map.put(arr[i],1);
            }
        }
        return map;
    }

    public static int uniqueNumber(int arr[]){
        HashMap<Integer,Integer> map = frequencyHashMap(arr);

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }

        return -1;
    }

    public static void rev(int arr[]){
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

    public static void moveZeroes(int arr[]) {

        int j = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] != 0 && arr[j] == 0) {

                // swap
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                j++;
            }
            else if (arr[j] != 0) {
                j++;
            }
        }
    }

    public static int[] slidingWindowSum(int arr[],int k){
        int ans[] = new int[arr.length-k+1];

        int right = k-1;

        for (int i = 0;i<arr.length;i++){
            ans[i] = sum(arr,i,right);
            right++;
        }

        return ans;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array : ");
        int n = sc.nextInt();

        int[] arr= new int[n];

        get(arr);
        print(arr);
        System.out.println();
        rev(arr);
        print(arr);

    }
}

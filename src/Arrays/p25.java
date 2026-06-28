package Arrays;

import java.util.HashMap;
import java.util.Scanner;

public class p25
{

    //Two sum optimal code o(n)
    public static int[] twoSum(int arr[],int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            int current = arr[i];
            int need = target - current;

            if (map.containsKey(need)) {
                int[] arrAns ={map.get(need),i};
                return arrAns;
            }
            map.put(current,i);

        }
        return null;
    }


    //Two sum -II with o(nlogn)
    public static int[] twoSum2(int arr[],int target){
        for (int i = 0;i<arr.length;i++){
            int current = arr[i];
            int need = target - arr[i];

            int left = i+1;
            int right = arr.length-1;

           while (left<=right){
                int mid = left + (right -  left) / 2;

                if (arr[mid] == need){
                    return new int[]{i+1,mid+1};
                }
                else if (arr[mid]<need){
                    left = mid+1;
                }
                else {
                    right = mid-1;
                }
           }
        }
        return new int[]{};
    }

    public static void printReverse(int arr[]){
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

    public static void bringZeroesFront(int arr[]){

        int j = 0;

        for(int i = 0;i< arr.length;i++){
            if (arr[i]!=0){
                j++;
            }
            else {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
    }

    public static void bringZeroesFront2(int arr[]) {
        int j = 0; // Pointer for the next position of zero

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                // Swap the zero found at index i with the element at index j
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                // Move the zero pointer forward
                j++;
            }
        }
    }

    public static void main(String[] args) {
        p1 p = new p1();

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size : ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        p.get(arr);
        p.print(arr);

        bringZeroesFront2(arr);
        System.out.println();
        p.print(arr);

        
    }
}

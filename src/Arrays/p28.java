package Arrays;

import java.util.ArrayList;
import java.util.List;


import static GeneralDSAPractise.p2.sc;

public class p28
{
    public static void printList(List<List<Integer>> lists){
        for (int i = 0;i<lists.size();i++){
            for (int j = 0;j<lists.get(i).size();j++){
                System.out.print(lists.get(i).get(j) + " ");
            }
            System.out.println();
        }
    }

    public static List<List<Integer>> threeSum(int arr[]){
        List<List<Integer>> lists = new ArrayList<>();

        for (int i = 0;i<arr.length;i++){
            for (int j = i+1;j<arr.length;j++){
                for (int k = j+1;k<arr.length;k++){
                    if (arr[i]+arr[k]+arr[j] == 0){
                        List<Integer> list = new ArrayList<>();
                        list.add(arr[i]);
                        list.add(arr[j]);
                        list.add(arr[k]);

                        lists.add(list);
                    }
                }
            }
        }

        return lists;
    }

    public static void sortArray(int arr[]){
        int left = 0;
        int right = arr.length-1;

        while (left<right){
            if (arr[left]<arr[right]){
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }
           else {
               left++;
               right--;
            }
        }
    }

    public static List<List<Integer>> threeSumOptimal(int arr[]){
        List<List<Integer>> lists = new ArrayList<>();

        return lists;
    }

    public static int[] twoSumII(int arr[],int target){
        int left = 0;
        int right = arr.length-1;

        while (left<right){
            int need = arr[left] + arr[right];

            if (need == target){
                return new int[]{left+1,right+1};
            }
            else if (need > arr[left]){
                left++;
            }
            else {
                right--;
            }
        }
        return new int[]{-1,-1};
    }

    public static void sortArrayZero(int arr[]){
        int left = 0;
        int right = arr.length-1;

        while (left<=right){
            if (arr[left] == 1 && arr[right] == 0){
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }
            else if (arr[left] == 0 && arr[right] == 1){
                left++;
                right--;
            }
            else {
                left++;
                right--;
            }
        }
    }

    public static void main(String[] args) {

        p1 p = new p1();

        System.out.print("Enter the size of array : ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        p.get(arr);
        p.print(arr);
        System.out.println();

        sortArrayZero(arr);
        p.print(arr);

    }
}

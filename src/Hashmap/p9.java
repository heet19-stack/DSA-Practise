package Hashmap;

import javax.print.attribute.HashDocAttributeSet;
import java.util.HashMap;
import java.util.Scanner;

public class p9
{
    static void arrayFrequency(int arr[]){
        HashMap<Integer,Integer> map = new HashMap<>();

        for (int i = 0;i<arr.length;i++){
            if (map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i]) + 1);
            }else {
                map.put(arr[i],1);
            }
        }

        for (Integer key : map.keySet()){
            System.out.println(key + " -> " + map.get(key));
        }
    }

    static void get(int arr[]){
        Scanner sc = new Scanner(System.in);

        for (int i = 0;i<arr.length;i++){
            System.out.println("Enter element" +i+ " : ");
            arr[i] = sc.nextInt();
        }
    }

    static void print(int arr[]){
        for (int i = 0;i<arr.length;i++){
            System.out.print(arr[i] + " ");

        }
    }

    static int countDistinctElements(int arr[]){

        HashMap<Integer,Integer> map = new HashMap<>();

        for (int i = 0;i<arr.length;i++){
            map.put(arr[i],1);
        }
        return map.size();
    }

    static int twoSum(int arr[],int target){
        int pair = 0;
        for (int i = 0;i<arr.length;i++){
            for (int j = 1+1;j<i;i++){
                if (arr[i] + arr[j] == target){
                    pair++;
                }
            }
        }
        return pair;
    }



    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size : ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        get(arr);
        System.out.println();
        print(arr);
        System.out.println();
        System.out.println("Total disinct count : " + countDistinctElements(arr));

    }
}

package Arrays;

import java.util.Scanner;

public class p6
{
    static public int findOccurence(int arr[],int x){
        int occurs = 0;
        int n = arr.length;;
        for (int i = 0;i<n;i++){
            if (arr[i] == x){
                occurs = i;
            }
        }
        return occurs;
    }
    static int findIndex(int arr[],int a){
       int occurence = 0;

       for (int i = 0;i<arr.length;i++){
           if (a<arr[i]){
               occurence++;
           }
       }
       return occurence;
    }
    public static void main(String[] args) {
        p1 p = new p1();

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of an array : ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        p.get(arr);
        p.print(arr);

//        System.out.print("Enter the number to find the last occurence : ");
//        int x = sc.nextInt();
//
//        System.out.print("Last occuring index : " + findOccurence(arr,x));

        System.out.print("Enter the number of striclty greater count : ");
        int a = sc.nextInt();

        System.out.print("Count : " + findIndex(arr,a));

    }
}

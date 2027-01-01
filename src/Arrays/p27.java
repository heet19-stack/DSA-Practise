package Arrays;

import static GeneralDSAPractise.p2.sc;

public class p27
{

    public static void SumOfQuery(int arr[],int q){
        while(q>=0){
            System.out.print("Enter l : ");
            int l = sc.nextInt();

            System.out.print("Enter r : ");
            int r = sc.nextInt();

            int sum = 0;
            for (int i = l;i<q;i++){

                sum = sum + arr[i];
            }
            System.out.println(sum);

            q--;
        }
    }

    public static void printArray(int arr[]){
        for (int i = 1;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void getArrayObaseIndex(int arr[]){
        for (int i = 1;i<arr.length;i++){
            System.out.print("Enter " + i + " element : ");
            arr[i] = sc.nextInt();
        }
    }
    public static void main(String[] args) {
        System.out.print("Enter the size of array : ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        getArrayObaseIndex(arr);
        printArray(arr);

        System.out.print("Enter q : ");
        int q = sc.nextInt();

        System.out.println();

        SumOfQuery(arr,q);
    }
}

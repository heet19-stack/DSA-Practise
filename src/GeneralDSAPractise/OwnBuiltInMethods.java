package GeneralDSAPractise;

import java.util.Scanner;

public class OwnBuiltInMethods
{
public static void getArray(int arr[]){
    Scanner sc = new Scanner(System.in);

    int element = 1;

    for (int i = 0;i<arr.length;i++){
        System.out.print("Enter element "+ element + " : ");
        arr[i] = sc.nextInt();
        element++;
    }
}

public static void printArray(int arr[]){
    System.out.println();
    System.out.print("You entered : ");
    System.out.print("[ ");
    for (int i = 0;i<arr.length;i++){
        System.out.print(arr[i] +" ");
    }
    System.out.println("]");
    System.out.println();
}
public static void createArray(){
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter the size of an array : ");
    int n = sc.nextInt();;

    int arr[] = new int[n];

    getArray(arr);
    printArray(arr);

}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array : ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        getArray(arr);
        printArray(arr);
    }
}

package Arrays;

import java.util.Scanner;

public class p1
{
    static public void get(int arr[]){
        Scanner sc = new Scanner(System.in);

        for (int i = 0;i<arr.length;i++){
            System.out.println("Enter element "+i+ " : ");
            arr[i] = sc.nextInt();
        }
    }
    static public void print(int arr[]){
        for (int i = 0;i< arr.length;i++){
            System.out.print(arr[i] + " ");
        }
    }
    static int sumOfArray(int arr[]){
        int sum = 0;

        for (int i = 0;i<arr.length;i++){
            sum = arr[i] + sum;
        }
        return sum;
    }

    static int greatestNumber(int arr[]){
        int largest = 0;

        for(int i = 0;i<arr.length;i++){
            if(arr[i]>largest){
                largest = arr[i];
            }
        }
        return largest;
    }

    static int secondLargest(int arr[]){
        int largest = greatestNumber(arr);
        int secondLargest = Integer.MIN_VALUE;
        for (int i = 0;i<arr.length;i++){
            if (arr[i]>secondLargest && arr[i]!=largest){
                secondLargest = arr[i];
            }
        }
        return secondLargest;
    }
    static void swap(int i,int j,int arr[]){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    static int[] reverse(int arr[]){
        int i = 0;
        int j = arr.length - 1;

        while (i<j){
            swap(i,j,arr);
            i++;
            j--;
        }
        return arr;
    }

    static boolean isSorted(int arr[]){
        for (int i = 0;i<arr.length - 1;i++){
            if (arr[i]>arr[i+1]){
                return false;
            }
        }
        return true;
    }

   static int countEvenNumber(int arr[]){
        int even = 0;

        for (int i = 0;i<arr.length;i++){
            if (arr[i]%2==0){
                even++;
            }
        }
        return even;
   }

    static int countOddNumber(int arr[]){
        int odd = 0;

        for (int i = 0;i<arr.length;i++){
            if (arr[i]%2!=0){
                odd++;
            }
        }
        return odd;
    }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array : ");
        int n = sc.nextInt();
        int arr[] =  new int[n];

        get(arr);
        print(arr);




    }
}

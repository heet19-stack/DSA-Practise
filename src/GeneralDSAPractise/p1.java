package GeneralDSAPractise;

import javax.crypto.KEM;
import java.util.HashMap;
import java.util.Scanner;

public class p1
{
    public static int highestNumber(int arr[]){
        int max = Integer.MIN_VALUE;

        for (int i = 0;i<arr.length;i++){
            if (arr[i]>max){
                max = arr[i];
            }
        }
        return max;
    }

    public static int countEvenNumbers(int arr[]){
        int even = 0;

        for (int i = 0;i<arr.length;i++){
            if (arr[i]%2 == 0){
                even++;
            }
        }
        return even;
    }

    public static int countOddNumbers(int arr[]){
        int odd = 0;

        for (int i = 0;i<arr.length;i++){
            if (arr[i]%2 != 0){
                odd++;
            }
        }
        return odd;
    }

    public static void reverseString(String str){
        String rev = "";
        for (int i = str.length()-1;i>=0;i--){
            char ch = str.charAt(i);
            System.out.print(ch);
        }
    }

    public static boolean isPalindrome(String str){
        String temp = str;

        String reverse = "";
        for (int i = str.length()-1;i>=0;i--){
            char ch = str.charAt(i);

            reverse = reverse + ch;
        }
        return temp.equals(reverse);
    }

    public static void countFrequency(String str){
        HashMap<Character,Integer> map = new HashMap<>();

        for (int i = 0;i<str.length();i++){
            char ch = str.charAt(i);

            if(map.containsKey(ch)){
                //map.put(ch,map.get(i) + 1);
                map.put(ch,map.get(ch)+1);
            }else {
                map.put(ch,1);
            }
        }

        for (Character key : map.keySet()){
            System.out.println(key + " -> " + map.get(key));
        }

    }

    public static Character firstNonRepeating(String str){
        HashMap<Character,Integer> map = new HashMap<>();

        for (int i = 0;i<str.length();i++){
            char ch = str.charAt(i);

            if(map.containsKey(ch)){
                //map.put(ch,map.get(i) + 1);
                map.put(ch,map.get(ch)+1);
            }else {
                map.put(ch,1);
            }
        }

        for(int i = 0;i<str.length();i++){
            char ch = str.charAt(i);

            if (map.get(ch) == 1){
                return ch;
            }
        }
        return '\0';
    }

    public static void moveAllZeroesToEnd(int arr[]){
        int j = 0;
        for (int i = 0;i<arr.length;i++){
            if (arr[i]!=0){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                j++;
            }
        }
    }



    public static void main(String[] args) {
        OwnBuiltInMethods p = new OwnBuiltInMethods();

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of an array : ");
        int n = sc.nextInt();;

        int arr[] = new int[n];

        p.getArray(arr);
        p.printArray(arr);

        moveAllZeroesToEnd(arr);
        p.printArray(arr);

//        System.out.print("Enter a string : ");
//        String str = sc.nextLine();

    }
}

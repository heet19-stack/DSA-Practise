package Strings;

import java.nio.channels.SelectableChannel;

public class p9
{

    public static Character substringMethod(String str, int i){
        char ch = str.charAt(i);
        return ch;
    }
    public static String substringMethod(String str, int i, int j){

        String ans = "";

        for(int k = i; k < j; k++){
            ans += str.charAt(k);
        }

        return ans;
    }

    public static boolean isPlaindrome(String str){

        String temp = str;
        String reverse = "";

        for (int i = str.length()-1;i>=0;i--){
            char ch = str.charAt(i);
            reverse = reverse + ch;
        }
        return reverse.equals(temp);
    }
    public static int totalPalindromicCount(String str){
        int count = 0;

       for (int i = 0;i<str.length();i++){
           for (int j = i+1;j<=str.length();j++){
                String substring = str.substring(i,j);
                boolean isPalindrome = isPlaindrome(substring);
                if (isPalindrome) count++;
           }
       }
        return count;
    }

    public static void main(String[] args) {

        //Concept of substrings
        String str = "Heet";


        System.out.println(str.substring(1,3));
        System.out.println(substringMethod(str,1,3));

    }
}

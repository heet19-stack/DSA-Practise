package Strings;

import java.util.Scanner;

public class p5
{
    static void reverseString(String str){

        for (int i = str.length()-1;i>=0;i--){
            System.out.print(str.charAt(i));
        }
    }

    static boolean isPalindrome(String str){
        String strCheck = "";

        for (int i = str.length()-1;i>=0;i--) {
            strCheck = strCheck + str.charAt(i);
        }
        if (str.equals(strCheck)){
            return true;
        }
        return false;
    }

    static int countVowels(String str){

        int vowel = 0;

        for (int i = 0;i<str.length();i++){

            String string = str.toLowerCase();

           char ch = string.charAt(i);

           if (
                   ch == 'a' || ch == 'e'
                   || ch == 'i' || ch == 'o'
                   || ch == 'u'
           ){
                vowel++;
           }
        }
        return vowel;
    }

    static int consonants(String str){
        String string = str.toLowerCase();

        int consonants = 0;
       for (int i = 0;i<string.length();i++){
           char ch = string.charAt(i);

           if (
                   ch != 'a' && ch != 'e'
                           && ch != 'i' && ch != 'o'
                           && ch != 'u' &&
                           !(ch>='0' && ch<='9')
           ){
               consonants++;
           }
       }
       return consonants;
    }

    static  int countDigits(String str){

        int count  = 0;
        for (int i = 0;i<str.length();i++){
            char ch = str.charAt(i);
            if (ch >= '0' && ch<='9')
            {
                count++;
            }
        }
        return count;
    }

    static int upperCase(String str){
        int count = 0;

        for (int  i = 0;i<str.length();i++){
            char ch = str.charAt(i);

            if (ch>='A' && ch<='Z'){
                count++;
            }
        }
        return count;
    }

    static int countLowercase(String str) {
        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                count++;
            }
        }

        return count;
    }

    static int countSpaces(String str){
        int count = 0;

        for (int  i = 0;i<str.length();i++){
            char ch = str.charAt(i);

            if (ch == ' '){
                count++;
            }
        }
        return count;
    }

    static int countSpecialCharacters(String str){
        int count  = 0;

        for (int  i = 0;i<str.length();i++){
            char ch = str.charAt(i);

            if (
                    !(ch>='0' && ch<='9') &&
                    !(ch>='A'  && ch<='Z') &&
                    !(ch>='a' && ch<='z') &&
                            (ch!=' ')
            ){
                count++;
            }
        }
        return count;
    }

    static int countLength(String str){
        int length = 0;

      char arr[] = str.toCharArray();

      for (char ch : arr){
          length++;
      }
      return length;
    }

    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);

        System.out.print("Enter the string : ");
        String str = sc.nextLine();

        System.out.println("Total consonants count : " + consonants(str));

    }


}

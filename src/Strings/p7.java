package Strings;

import java.util.Scanner;

public class p7
{
    public static char toUpperCase(char ch){
        if (ch>= 'A' && ch<='Z') return  ch;
        char upperCaseCh = (char)(ch-32);
        return upperCaseCh;
    }

    public static char toLowerCase(char ch){
        if (ch>='a' && ch<='z') return ch;
        char lowerCase = (char)(ch+32);
        return lowerCase;
    }

    public static boolean isAlphabet(char ch){
        if ((ch>='A' && ch<='Z') || (ch>='a' && ch<='z')){
            return true;
        }
        return false;
    }

    public static boolean isDigit(char ch){
        if (ch>='0' && ch<='9') return true;
        return false;
    }

    public static boolean isVowel(char ch){
        if ((ch=='a' || ch == 'A') ||
                (ch == 'e' || ch =='E')
                || (ch == 'i' || ch=='I') ||
                (ch=='o' || ch=='O') ||
                (ch=='u' || ch=='U')){
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the character :");
        char ch = sc.next().charAt(0);


    }
}

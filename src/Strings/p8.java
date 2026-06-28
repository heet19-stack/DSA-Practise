package Strings;

import java.util.Scanner;

public class p8
{
    public static String toggleString(String str){

        String toggledString = "";

        for (int i = 0;i<str.length();i++){

            char ch = str.charAt(i);

            if (ch>='A' && ch<='Z'){
                ch = (char) (ch + 32);
                toggledString = toggledString + ch;
            } else if (ch >= 'a' && ch<='z') {
                ch = (char) (ch - 32);
                toggledString = toggledString + ch;
            }
            else {
                toggledString = toggledString + ch;
            }
        }
        return toggledString;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string : ");
        String str = sc.nextLine();

        System.out.println(toggleString(str));
    }
}

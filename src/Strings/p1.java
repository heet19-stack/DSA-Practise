package Strings;

public class p1
{
    public static void main(String[] args) {
        String name = "Heet";

        System.out.println(name.length());

        // char ch = name[3];   not allowed
        // therefore Char At
        char ch = name.charAt(1);
        System.out.println(name.charAt(1));

        // find the index of the character in the string
        String str = "Raghav Garg";
        int index = str.indexOf("a"); // 1 it finds the first occurence
        System.out.println(str.indexOf("a"));


    }
}

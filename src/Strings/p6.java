package Strings;

public class p6
{
    public static void main(String[] args) {

        //Printing ascii value
        char ch = 'A';
        int ascii = ch;

        //converting ascii value into a character again
        char ch1 = (char)ascii;
        System.out.print(ch1);



       // ASCII difference between lowercase and uppercase letters is 32.

        //Converting uppercase into lower case
        char ch2 = 'A';
       char ch3 = (char)(ch2 + 32);

       //converting lower case to upper case
        char ch4 = 'a';
        char ch5 = (char)(ch4-32);

        //Check if the character is lower case
        char ch6 = 'a';
        if (ch6>='a' && ch<='z'){
            //Lower case
        }

        //Check if the character is uppercase
        char ch7 = 'A';
        if (ch>='A' && ch<='Z'){
            //Uppercase
        }

        //Check if the character is digit
        if (ch>='0' && ch<='9'){
            //Digit
        }

        //Get positon of a character in A B C D .......X Y Z
        char ch8 = 'h';
        int position = (ch-'a');




    }
}

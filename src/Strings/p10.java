package Strings;

public class p10
{

    public static String reverseWord(String word){
        String reversed = "";
        for (int i = word.length()-1;i>=0;i--){
            char ch = word.charAt(i);
            reversed = reversed + ch;
        }
        return reversed;
    }
    public static String reverseWordInSentence(String str){
     String ans = "";
     String word = "";

     for (int i = 0;i<str.length();i++){

         char ch = str.charAt(i);
         if (ch!=' '){
             word = word + ch;
         }else {
             ans = ans+reverseWord(word);
             ans = ans + " ";
             word = "";
         }
     }
        ans = ans + reverseWord(word);
     return ans;
    }

    public static void main(String[] args) {
        String str = "lovely view";

        System.out.println(reverseWordInSentence(str));


    }
}

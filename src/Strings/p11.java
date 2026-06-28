package Strings;

public class p11
{
    //Leet code practise
    public static String reverseWord(String word){
        String reversed = "";
        for (int i = word.length()-1;i>=0;i--){
            char ch = word.charAt(i);
            reversed = reversed + ch;
        }
        return reversed;
    }
    public static String reverseSentence(String word){
        String word1 = "";
        String ans = "";

        int space = 0;

        for (int i = word.length()-1;i>=0;i--){
            char ch = word.charAt(i);



            if (ch!=' '){
                word1 = word1 + ch;
            }else {
                ans = ans + reverseWord(word1);
                ans = ans + " ";
                word1 = "";
                space++;
            }
        }
        ans = ans + reverseWord(word1);

        return ans;
    }

    public static String leetCode(String str){
        String ans = "";
        for (int i = 0;i<str.length();i++) {
            char ch = str.charAt(i);

            if (ch == ' ') {

            }
        }
        return ans;
    }

    public static void main(String[] args) {
        String str ="a good   example";

        //you with agree I

        System.out.println(reverseSentence(str));
    }
}

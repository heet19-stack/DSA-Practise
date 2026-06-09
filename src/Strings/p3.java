package Strings;

public class p3
{
    public static void main(String[] args) {

        String lang = "Java";

        int a = 0;
        for (int i = 0;i<lang.length();i++){
            if (lang.charAt(i) == 'a'){
                a++;
            }
        }
        String lang1 = "JaVa";
        int upperCase = 0;
        for (int i = 0;i<lang1.length();i++){
           char ch = lang1.charAt(i);
           if (ch>='A' && ch<='Z'){
               upperCase++;
           }
        }

        String s1 = "abc";
        String s2 = "def";

        System.out.println(s1.concat(s2));

        String s3 = "abcdefgh";
//        System.out.println(s3.substring(3));
//        System.out.println(s3.substring(1,4));

        String s = "abcd";

        for (int i = 0;i<s.length();i++){
            for (int j = i+1;j<s.length()+1;j++){
                System.out.print(s.substring(i,j) + " ");
            }
        }


    }
}

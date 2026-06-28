package Strings;

public class p12 {

    public static boolean verifyPalindrome(String ans){
        String temp = ans;
        String reverse = "";

        for (int i = ans.length()-1;i>=0;i--){
            char ch = ans.charAt(i);
            reverse = reverse + ch;
        }
        return reverse.equals(temp);
    }

//   public static boolean isPalindrome(String str) {
//       String ans = "";
//        String final_ans = "";
//       for (int i = 0;i<str.length();i++){
//
//           char ch = str.charAt(i);
//           if (ch>=48 && ch<=57) continue;
//
//           if (ch>=65 && ch<=122){
//             if (ch>=65 && ch<=90)
//
//                ch = (char) (ch + 32);
//             ans = ans + ch;
//           }
//       }
//
//       return verifyPalindrome(ans);
//   }

   public static boolean isPalindrome(String s){
        String ans = "";

        for (int i = 0;i<s.length();i++){
            char ch = s.charAt(i);


            if ((ch>=48 && ch<=57) || (ch>=65 && ch<=90)){
                if (ch>=65 & ch<90){
                    ch = (char) (ch+32);
                }
                ans = ans + ch;
            }

            }

        return verifyPalindrome(ans);
   }
    public static void main(String[] args) {
        String str = "0P";
        System.out.println(isPalindrome(str));
    }
}

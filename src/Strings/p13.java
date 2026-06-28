package Strings;

class p13 {
    public static boolean verifyPalindrome(String ans){
        String temp = ans;
        String reverse = "";

        if(ans.length() == 1){
            return true;
        }

        for (int i = ans.length()-1;i>=0;i--){
            char ch = ans.charAt(i);
            reverse = reverse + ch;
        }
        return reverse.equals(temp);
    }
    public static boolean isPalindrome(String s){
        String ans = "";

        for (int i = 0;i<s.length();i++){
            char ch = s.charAt(i);

            if ((ch>='0' && ch<='9') || (ch>='A' && ch<='Z')|| (ch>='a' && ch<='z')){
                if (ch>='A' && ch<='Z'){
                    ch = (char) (ch+32);
                }
                ans = ans + ch;
            }
        }
        return verifyPalindrome(ans);
    }

    public static void main(String[] args) {

    }
}

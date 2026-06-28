package Strings;

import java.util.HashMap;

public class p15
{
    public static boolean isValidPalindrome(String str){

        int left = 0;
        int right = str.length()-1;

        while (left<right){

            if (!(Character.isLetterOrDigit(str.charAt(left)))){
                left++;
                continue;
            }
            if (!(Character.isLetterOrDigit(str.charAt(right)))){
                right--;
                continue;
            } else if (Character.toLowerCase(str.charAt(left)) != Character.toLowerCase(str.charAt(right))) return false;

            left++;
            right--;
        }

        return true;

    }
    public static boolean isVowel(char ch){
        if ((ch=='a') || (ch=='e') || (ch=='i')
                || (ch=='o') || (ch=='u')
                || (ch=='A') || (ch=='E') || (ch=='O')
                ||(ch=='U') || (ch=='I') ) {
            return true;
        }
        return false;
    }

    public static String reverseVowels(String s){

        char ch[] = s.toCharArray();

        int left = 0;
        int right = ch.length-1;

        while (left<right){
            char chLeft = ch[left];
            char chRight = ch[right];

            if (!(isVowel(chLeft))){
                left++;
            }
            else if (!(isVowel(chRight))){
                right--;
            }
            else {
                char temp = ch[left];
                ch[left] = ch[right];
                ch[right] = temp;

                left++;
                right--;
            }
        }

        return new String(ch);
    }

    public static String reverseWord(String word){
        String reversed = "";
        for (int i = word.length()-1;i>=0;i--){
            char ch = word.charAt(i);
            reversed = reversed + ch;
        }
        return reversed;
    }

    public static String reverseSentence(String str){
        String ans = "";
        String word = "";

        for (int i = str.length()-1;i>=0;i--){
            char ch = str.charAt(i);
            if (ch!=' '){
                word = word + ch;
            }
            else{
                ans = ans + reverseWord(word);
                ans = ans + " ";
                word = "";
            }
        }
        ans = ans+word;
        return ans.trim();
    }


    public static String reverseSentence2(String str){

        String s[] = str.split(" +");

        StringBuilder sb = new StringBuilder();
        for (int i = s.length-1;i>=0;i--){
            sb.append(s[i]);
            sb.append(" ");
        }
        return sb.toString().trim();
    }

    public static int[] twoSum(int arr[],int target){
        int ans[] = new int[2];

        for (int i = 0;i<arr.length;i++){
            for (int j = i+1;j<arr.length;j++){
                if (arr[i] + arr[j] == target){
                    ans[0] = arr[i];
                    ans[1] = arr[j];

                    return ans;
                }
            }
        }
        return ans;
    }


    public static void main(String[] args) {
        String str = "ma,    m";
        String s = "IceCreAm";

       String s2 = "A lovely day";
        System.out.println(reverseSentence2(s2));
    }
}

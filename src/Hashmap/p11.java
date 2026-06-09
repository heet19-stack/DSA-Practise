package Hashmap;

import java.util.HashMap;
import java.util.Scanner;

public class p11
{

   static boolean isAanagram(String str1,String str2){

       if (str1.length()!=str2.length()) return false;

       HashMap<Character,Integer> map1 = new HashMap<>();

       for (int i = 0;i<str1.length();i++){
           char ch = str1.charAt(i);

           if (map1.containsKey(ch)){
               map1.put(ch,map1.get(ch) + 1);
           }else {
               map1.put(ch,1);
           }
       }

       HashMap<Character,Integer> map2 = new HashMap<>();

       for (int i = 0;i<str2.length();i++){
           char ch = str2.charAt(i);

           if (map2.containsKey(ch)){
               map2.put(ch, map1.get(ch) + 1);
           }else {
               map2.put(ch,1);
           }
       }
       return map1.equals(map2);
   }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the string : ");
        String str = sc.nextLine();

    }
}

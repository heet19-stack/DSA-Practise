package Hashmap;

import java.util.HashMap;

public class p7
{

    static boolean isAnagram(String s1,String s2){
        if (s1.length()!=s2.length()){
            return false;
        }

        HashMap<Character,Integer> map1 = new HashMap<>();

        for (int i = 0;i<s1.length();i++){
            char ch = s1.charAt(i);

            if (map1.containsKey(ch)){
                map1.put(ch, map1.get(ch) + 1);
            }else {
                map1.put(ch,1);
            }
        }

        HashMap<Character,Integer> map2 = new HashMap<>();

        for (int  i = 0;i<s2.length();i++){
            char ch = s2.charAt(i);

            if (map2.containsKey(ch)){
                map2.put(ch, map2.get(ch) + 1);
            }else {
                map2.put(ch,1);
            }
        }

      return map1.equals(map2);
    }
    public static void main(String[] args) {

    }
}

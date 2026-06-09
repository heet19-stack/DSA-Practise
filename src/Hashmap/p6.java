package Hashmap;

import java.util.HashMap;

public class p6
{
    public static void main(String[] args) {
        String str = "banana";

        HashMap<Character,Integer> map = new HashMap<>();

        for (int i = 0;i<str.length();i++){
            char ch = str.charAt(i);

          if (map.containsKey(ch)){
              map.put(ch, map.get(ch) + 1);
          }else {
              map.put(ch,1);
          }
        }
        for (Character key : map.keySet()){
            System.out.println(key + " ->" + map.get(key));
        }
    }
}

package Hashmap;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Handler;

public class p4
{
    public static void main(String[] args) {
        HashMap<String,Integer> map = new HashMap<>();

        map.put("Apple", 10);
        map.put("Banana", 20);
        map.put("Mango", 30);


        //Iterating keys
        for (String key : map.keySet()){
            System.out.println(key);
        }

        //Iterating values
        for (Integer value : map.values()){
            System.out.println(value);
        }

        //Iterating key and values both
        for (Map.Entry<String,Integer> entry : map.entrySet()){
            System.out.println("Key : " + entry.getKey()
             + " -> "+entry.getValue());
        }

        //Alternate for both key and value
        for (String key : map.keySet()){
            System.out.println(key + " -> " + map.get(key));
        }


    }
}

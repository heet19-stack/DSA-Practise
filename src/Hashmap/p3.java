package Hashmap;

import java.util.HashMap;
import java.util.Map;

public class p3
{
    public static void main(String[] args) {
        HashMap<Integer,String> map = new HashMap<>();

        map.put(101,"Heet");
        map.put(102,"Rahul");
        map.put(103,"Priya");

        // key
        for (Integer key : map.keySet()){
            System.out.println(key);
        }

        // values
        for (String value : map.values()){
            System.out.println(value);
        }

        //key + values
        for (Map.Entry<Integer,String> entry : map.entrySet())
        {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}

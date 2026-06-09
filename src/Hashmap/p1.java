package Hashmap;

import java.util.HashMap;

public class p1
{
    public static void main(String[] args) {
        HashMap<Integer,String> map = new HashMap<>();

        map.put(101,"Heet");
        map.put(102,"Rahul");
        map.put(103,"Priya");

        System.out.println(map.hashCode());
    }
}

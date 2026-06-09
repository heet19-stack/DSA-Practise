package Hashmap;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class p2
{
    public static void main(String[] args) {
        HashMap<Integer,String> map = new HashMap<>(32,0.75f);

        map.put(1,"Heet");
        map.put(2,"Virat");
        map.put(3,"Rahul");
        map.put(4,"Raj");
        map.put(5,"Priya");


        Scanner sc = new Scanner(System.in);

        System.out.print("Enter key : ");
        int key = sc.nextInt();

        System.out.println(map.get(key));

        System.out.print("Enter whether it exists : ");
        int num = sc.nextInt();

        System.out.println(map.containsKey(num));

        System.out.print("Enter whether the name exisits : ");
        String name = sc.next();

        System.out.println(map.containsValue(name));
    }
}

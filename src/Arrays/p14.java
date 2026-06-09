package Arrays;

import java.util.ArrayList;

public class p14
{
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");

        System.out.println(fruits);

        fruits.add(1,"Orange");
//        System.out.println(fruits.get(1));
//
//        for (int i = 0;i<fruits.size();i++){
//            System.out.println(fruits.get(i));
//        }

        ArrayList<Integer> nums = new ArrayList<>();

        nums.add(100);
        nums.add(200);
        nums.add(300);

        nums.remove(Integer.valueOf(200));
        System.out.println(nums);
    }
}

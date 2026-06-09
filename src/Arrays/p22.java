package Arrays;

import java.util.ArrayList;

public class p22
{
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("Apple");
        fruits.add("Mango");
        fruits.add("Banana");

//        for (String fruit : fruits){
//            System.out.println(fruit);
//        }
        fruits.forEach(fruit-> System.out.println(fruit));

        ArrayList<Integer> nums = new ArrayList<>();

        nums.add(1);
        nums.add(2);
        nums.add(3);
        nums.add(4);
        nums.add(5);

        nums.stream().map(num->num*num)
                .forEach(System.out::print);

        System.out.println();

        nums.stream().filter(num->num%2==0)
                .forEach(System.out::print);

    }
}

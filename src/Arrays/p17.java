package Arrays;

import java.util.ArrayList;

public class p17
{
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>();

        nums.add(10);
        nums.add(20);
        nums.add(30);
        nums.add(40);

//        nums.forEach(num-> System.out.println(num));
//        System.out.println(nums.size());

        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");

       boolean ifContain = fruits.contains("Mango");

        System.out.println(ifContain);

        fruits.remove(2);
        fruits.remove("Banana");

        nums.forEach(num-> System.out.println(num));

        nums.stream()
                .map(num->num*num)
                .forEach(num-> System.out.println(num));

        nums.stream()
                .filter(num->num>50)
                .forEach(num-> System.out.println(num)); // i was not able to with for count using stream so i used normal loop

        int count = 0;
        for (int num : nums){
            if (num>50){
                count++;
            }
        }
        System.out.println(count);

        //Level 3
        nums.stream()
                .filter(num->num%2==0)
                .forEach(num-> System.out.println(num));

        nums.stream()
                .filter(num->num>100)
                .forEach(num-> System.out.println(num));

        nums.stream()
                .map(num->num*2)
                .forEach(num-> System.out.println(num));

        ArrayList<String> names = new ArrayList<>();

        names.add("heet");
        names.add("rahul");
        names.add("raj");

        names.stream()
                .map(name->name.toUpperCase())
                .forEach(name-> System.out.println(name));

        //Level 4

        nums.stream()
                .filter(num->num%2!=0)
                .map(num-> num * num)
                .forEach(num-> System.out.println(num));


        names.stream()
                .filter(name->name.startsWith("A"))
                .forEach(System.out::println);

    }


}

package Arrays;

import java.util.ArrayList;

public class p16
{
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>();

        nums.add(10);
        nums.add(15);
        nums.add(20);
        nums.add(25);

        nums.stream()
                .filter(num->num>15)
                .forEach(num-> System.out.println(num));

        nums.stream()
                .map(num->num*2)
                .forEach(num-> System.out.println(num));
    }
}

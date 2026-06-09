package Arrays;

import java.util.ArrayList;
import java.util.Scanner;

public class p20
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> nums = new ArrayList<>();

        nums.add(1);
        nums.add(2);
        nums.add(3);
        nums.add(4);
        nums.add(5);
        nums.add(6);
        nums.add(7);
        nums.add(8);

        System.out.print("Enter the number to find : ");
        int target = sc.nextInt();

        boolean isFound = false;

        for (int num : nums){
            if (num == target){
                isFound = true;
                break;
            }
        }
        if (isFound){
            System.out.println("Number is present");
        }else {
            System.out.println("Number not found");
        }
    }
}

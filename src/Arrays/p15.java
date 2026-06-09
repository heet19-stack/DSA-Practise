package Arrays;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class p15
{
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");

        Iterator<String> it = fruits.iterator();

//        while (it.hasNext()){
//            System.out.println(it.next());
//        }

//        ListIterator<String> li = fruits.listIterator();
//
//        System.out.println("Forward : ");
//        while (li.hasNext()){
//            System.out.println(li.next());
//        }
//        System.out.println("Backward : ");
//        while (li.hasPrevious()){
//            System.out.println(li.previous());
//        }

//        fruits.forEach(string ->System.out.println(string));
//
//        fruits.stream().forEach(string -> System.out.println(string));

        fruits.stream().filter(fruit->fruit.startsWith("M"))
                .forEach(fruit-> System.out.println(fruit));


    }
}

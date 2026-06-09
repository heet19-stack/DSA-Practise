package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;


class StringLengthComparator implements Comparator<String> {
    @Override
    public int compare(String s1,String s2){
        return s1.length() - s2.length();
    }
}
//class MyComparator implements Comparator<Integer>{
//   @Override
//    public int compare(Integer O1,Integer O2){
//       return O2 - O1;
//   }
 //}
public class p21
{
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();

        list.add(2);
        list.add(10);
        list.add(1);
        list.add(5);

        list.add(8);

        list.sort((a,b)->a - b);
        System.out.println(list);

        List<String> words = Arrays.asList("banana", "apple", "date");
        words.sort(new StringLengthComparator());
        System.out.println(words);

        words.sort((a,b)->a.length() - b.length());

    }
}

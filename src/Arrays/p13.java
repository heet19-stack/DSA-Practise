package Arrays;

import java.util.ArrayList;
class MyArrayList {

    Object[] arr = new Object[10];
    int size = 0;

    void add(Object value) {

        if(size == arr.length) {
            resize();
        }

        arr[size] = value;
        size++;
    }

    void resize() {

        Object[] newArr = new Object[arr.length * 2];

        for(int i = 0; i < arr.length; i++) {
            newArr[i] = arr[i];
        }

        arr = newArr;
    }

    Object get(int index) {
        return arr[index];
    }
}
public class p13
{
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();

        a.add(1);
        a.add(2);
        a.add(3);

        System.out.println(a);
    }
}

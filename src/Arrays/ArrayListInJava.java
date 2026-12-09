package Arrays;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class ArrayListInJava {
    public static  void main(String[] args){
        ArrayList<Integer> arr = new ArrayList<>();

        arr.add(18);
        arr.add(83);
        arr.add(57);
        arr.add(33);
        arr.add(100);

        System.out.println(arr);

        arr.set(3,99);

        System.out.println(arr);

        arr.remove(4);

        System.out.println(arr);

        arr.add(1 , 69);

        System.out.println(arr);

        Collections.reverse(arr);

        System.out.println(arr);
    }
}

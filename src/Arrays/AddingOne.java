package Arrays;

import java.util.Vector;

public class AddingOne {
    public static void main(String[] args) {
        Vector<Integer> arr = new Vector<>();

        arr.add(1);
        arr.add(9);
        arr.add(7);
        arr.add(2);
        arr.add(9);
        int carry = 0;
        System.out.println(arr);

        for (int i = arr.size() - 1; i >= 0; i--) {
            if (arr.get(i) == 9) {
                arr.set(i, 0);
                carry = 1;
            }
            else {
                arr.set(i,arr.get(i) + carry);
                carry = 0;
            }
        }
            System.out.println(arr);
    }
}

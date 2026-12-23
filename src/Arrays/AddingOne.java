package Arrays;

import java.util.Vector;

public class AddingOne {
    public static void main(String[] args) {
        Vector<Integer> arr = new Vector<>();

        arr.add(1);
        arr.add(8);
        arr.add(9);
        arr.add(6);
        System.out.println(arr);

      int n = arr.size();
      int carry = 1;
    for (int i = n-1; i >= 0; i--) {
        int sum = arr.get(i) + carry;
        arr.set(i, sum % 10);
        carry = sum / 10;
    }
    }
}

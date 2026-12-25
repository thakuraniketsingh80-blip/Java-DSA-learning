package Arrays;

import java.util.Vector;

public class AddingOne {
    public static void main(String[] args) {
        Vector<Integer> arr = new Vector<>();

        arr.add(9);
        arr.add(9);
        arr.add(9);
        System.out.print(arr + " + 1 ");

        int n = arr.size();

        for (int i = n - 1; i >= 0; i--) {
            if (arr.get(i) < 9) {
                arr.set(i, arr.get(i) + 1);
                break;
            }
            arr.set(i, 0);
            if (i == 0) {
                arr.add(0, 1);
            }
        }

        System.out.println("= " + arr);
    }
}
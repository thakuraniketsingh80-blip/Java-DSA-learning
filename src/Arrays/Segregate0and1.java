package Arrays;

import java.util.Scanner;

public class Segregate0and1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your array length: ");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.print("Enter your array elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int k = 0, l = arr.length - 1, temp;
        while (k < l) {
            if (arr[k] == 1 && arr[l] == 0) {
                temp = arr[l];
                arr[l] = arr[k];
                arr[k] = temp;
            }
            if (arr[k] == 0) {
                k++;
            }

            if (arr[l] == 1) {
                l--;
            }
        }
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
        sc.close();
    }
}


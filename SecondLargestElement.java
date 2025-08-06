import java.util.*;

public class SecondLargestElement {
    public static void secondLargest(int[] arr) {
        int firstMax = arr[0];
        int secondMax = arr[1];

        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];
            if (num > firstMax) {
                firstMax = num;
            }

            for (int j = 1; j < arr.length; j++) {
                int num1 = arr[j];
                if (num1 > secondMax) {
                    secondMax = num1;
                }
            }
        }

        System.out.println("firstMax :" + firstMax);
        System.out.println("secondMax :" + secondMax);
    }

    public static void main(String[] args) {
        int[] arr = {10, 5, 20, 8};
        secondLargest(arr);
    }
}

import java.util.*;

class Max_elm_in_Array {
    public static void main(String[] args) {
        int n;
        System.out.println("Enter the size of Array");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the array elements");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            System.out.println((i + 1) + " Element is => " + arr[i]);
        }

        int max = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("Maximum element is => " + max);
        sc.close();
    }
}

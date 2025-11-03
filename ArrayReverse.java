import java.util.*;

public class ArrayReverse {

    public static void Rev(int n, int array[]) {
        for(int i = 0; i < n / 2; i++) {
            int temp = array[i];
            array[i] = array[n - i - 1];
            array[n - i - 1] = temp;
        }
        System.out.println("The reversed array is:");
        for(int i = 0; i < n; i++) {
            System.out.println(array[i]);
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n = sc.nextInt();
        int[] array = new int[n];

        System.out.println("Enter the array elements:");
        for(int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

        Rev(n, array);
    }
}

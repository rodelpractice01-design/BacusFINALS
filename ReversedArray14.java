
/**
 * Write a description of class ReversedArray here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ReversedArray14
{
    public static void main(String[] args) {

        int[] arr = { 1, 2, 3, 4, 5 };

        System.out.print("Original Array: ");
        for (int v = 0; v < arr.length; v++) {
            System.out.print(arr[v] + " ");
        }
        System.out.println();

        System.out.print("Array in Reverse Order: ");
        for (int v = arr.length - 1; v >= 0; v--) {
            System.out.print(arr[v] + " ");
        }
        System.out.println();
    }
}

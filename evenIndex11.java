
/**
 * Write a description of class evenIndex here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class evenIndex11
{
    public static void main(String[] args) {

        int[] arr = { 1, 5, 2, 6, 8, 7, 22 };

        System.out.print("Original array: ");
        for (int v = 0; v < arr.length; v++) {
            System.out.print(arr[v] + " ");
        }
        System.out.println();

        System.out.print("Elements at even indices: ");
        for (int v = 0; v < arr.length; v += 2) {
            System.out.print(arr[v] + " ");
        }
        System.out.println();
    }
}


/**
 * Write a description of class FindIndex here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class FindIndex10
{
    public static void main(String[] args) {
        int[] arr = { 5, 7, 9, 4, 8, 3 };

        int index = 0;

        for (int v = 0; v < arr.length; v++) {
            if (arr[v] % 2 == 0) { 
                index = v;
                break;
            }
        }

        if (index != -1) {
            System.out.println("The first even number is at index: " + index);
        } else {
            System.out.println("No even number found in the array.");
        }
    }
}
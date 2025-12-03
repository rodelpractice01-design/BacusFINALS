
/**
 * Write a description of class ThreeXappeared here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ThreeXappeared12
{
    public static void main(String[] args) {
        
        int[] arr = { 1, 2, 1, 3, 1, 4, 1, 5 };
        int target = 1;
        int count = 0;

        System.out.print("Array: ");
        for (int v = 0; v < arr.length; v++) {
            System.out.print(arr[v] + " ");
        }
        System.out.println();

        for (int v = 0; v < arr.length; v++) {
            if (arr[v] == target) {
                count++;
            }
            if (count >= 3) {
                break;
            }
        }

        if (count >= 3) {
            System.out.println(target + " appears atleast 3 times in the array.");
        } else {
            System.out.println(target + " appears less than 3 times in the array.");
        }
    }
}

/**
 * Write a description of class ArrayDuplicate here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ArrayDuplicate18
{
    public static void main(String[] args) {
        int[] arr = { 6, 1, 6, 7, 2, 2 };
        System.out.print("Array: ");
        for (int v = 0; v < arr.length; v++) {
            System.out.print(arr[v] + " ");
        }
        System.out.println();
        boolean hasDuplicate = false;
        for (int v = 0;  v < arr.length; v++) {
            for (int z = v + 1; z < arr.length; z++) {
                if (arr[v] == arr[z]) {
                    hasDuplicate = true;
                    break;
                }
            }
            if (hasDuplicate) {
                break;
            }
        }
        if (hasDuplicate) {
            System.out.println("The array contains duplicate values.");
        } else {
            System.out.println("The array does not contain duplicate values.");
        }
    }
}
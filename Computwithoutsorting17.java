
/**
 * Write a description of class Computwithoutsorting here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Computwithoutsorting17
{
    public static void main(String[] args) {

        int[] arr = { 25, 43, 3, 12, 32, 9 };

        System.out.print("Array: ");
        for (int v = 0; v < arr.length; v++) {
            System.out.print(arr[v] + " ");
        }
        System.out.println();

        int highest, secondHighest;
        if (arr[0] > arr[1]) {
            highest = arr[0];
            secondHighest = arr[1];
        } else {
            highest = arr[1];
            secondHighest = arr[0];
        }

        for (int v = 2; v < arr.length; v++) {
            if (arr[v] > highest) {
                secondHighest = highest;
                highest = arr[v];
            } else if (arr[v] > secondHighest && arr[v] != highest) {
                secondHighest = arr[v];
            }
        }

        System.out.println("The second highest number is: " + secondHighest);
    }
}
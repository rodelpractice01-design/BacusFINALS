
/**
 * Write a description of class GreaterthanTWENTY here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GreaterthanTWENTY20
{
    public static void main(String[] args) {

        int[] numbers = { 10, 50, 45, 25, 30, 15, 70 };

        System.out.print("Even numbers greater than 20: ");
        for (int v = 0; v < numbers.length; v++) {
            if (numbers[v] > 20 && numbers[v] % 2 == 0) {
                System.out.print(numbers[v] + " ");
            }
        }
        System.out.println();
    }
}

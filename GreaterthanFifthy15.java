
/**
 * Write a description of class GreaterthanFifthy here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class GreaterthanFifthy15
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[5];

        for (int v = 0; v< numbers.length; v++) {
            System.out.print("Enter Number " + (v + 1) + ": ");
            numbers[v] = sc.nextInt();
        }

        System.out.print("Numbers Entered: ");
        for (int v = 0; v < numbers.length; v++) {
            System.out.print(numbers[v] + " ");
        }
        System.out.println();

        System.out.print("Numbers Greater than 50: ");
        for (int v = 0; v < numbers.length; v++) {
            if (numbers[v] > 50) {
                System.out.print(numbers[v] + " ");
            }
        }
        System.out.println();

        sc.close();
    }
}
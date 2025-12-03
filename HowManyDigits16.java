
/**
 * Write a description of class HowManyDigits here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class HowManyDigits16
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        String numStr = sc.nextLine();

        int length = numStr.length();

        System.out.println("The number of digits: " + length);
        sc.close();
    }
}
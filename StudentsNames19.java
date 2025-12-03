
/**
 * Write a description of class StudentsNames here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class StudentsNames19
{
    public static void main(String[] args) {

        String[] students = { "Bacus", "Macapaz", "Pagayon", "Arcite" };
        int[] grades = { 87, 73, 94, 79 };
        System.out.println("Students and their grades:");
        
        for (int v = 0; v < students.length; v++) {
            System.out.println(students[v] + " : ");
        }
        
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter a student's name to find their grade: ");
        String name = sc.nextLine();

        boolean found = false;
        for (int v = 0; v < students.length; v++) {
            if (students[v].equalsIgnoreCase(name)) {
                System.out.println(students[v] + "'s grade is: " + grades[v]);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }

        sc.close();
    }
}
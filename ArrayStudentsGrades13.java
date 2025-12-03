
/**
 * Write a description of class ArrayStudentsGrades here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ArrayStudentsGrades13
{
    public static void main(String[] args) {

        int[] grades = { 60,65,70,75,80,85,90,95};
        int passed = 0;
        int failed = 0;

        System.out.print("Grades: ");
        for (int v = 0; v < grades.length; v++) {
            System.out.print(grades[v] + " ");
        }
        System.out.println();

        for (int v = 0; v < grades.length; v++) {
            if (grades[v] >= 75) {
                passed++;
            } else {
                failed++;
            }
        }

        System.out.println("Number of Students who Passed: " + passed);
        System.out.println("Number of Students who Failed: " + failed);
    
    }
}
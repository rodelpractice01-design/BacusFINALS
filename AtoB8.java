
/**
 * Write a description of class AtoB here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class AtoB8
{
    public static void main(String[] args) {
        int[] A = {2, 4, 6, 8, 10};
        int[] B = new int[A.length]; 

        System.out.print("Array A: ");
        for (int v = 0; v < A.length; v++) {
            System.out.print(A[v] + " ");
        }
        System.out.println();

        for (int v = 0; v < A.length; v++) {
            B[v] = A[v];
        }

        System.out.print("Copied to Array B: ");
        for (int v = 0; v < B.length; v++) {
            System.out.print(B[v] + " ");
        }
        System.out.println();
    }
}

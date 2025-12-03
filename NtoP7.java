
/**
 * Write a description of class NtoP here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class NtoP7
{
    public static void main(String[] args) {
        int[] arr = { -3, 7, -2, 5, -15, 9, -6 };
        
        System.out.print("From Negative: ");
        for (int v = 0; v < arr.length; v++) {
            System.out.print(arr[v] + " ");
        }
        System.out.println();

     
        for (int v = 0; v < arr.length; v++) {
            if (arr[v] < 0) {
                arr[v] = -arr[v]; 
            }
        }

       
        System.out.print("Converted To Positive: ");
        for (int v = 0; v < arr.length; v++) {
            System.out.print(arr[v] + " ");
        }
        System.out.println();
    }
}



/**
 * Write a description of class minmax here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class minmax4
{
    public static void main(String[]args){
        int[] arr= {7,6,2,5,21};
        int smallest = arr[0];
        int largest = arr[0];
        for (int v=1; v < arr.length; v++){
            if(arr[v] < smallest){
                smallest = arr[v];
            }
            if(arr[v] > largest){
                largest = arr[v];
            }
        }
        System.out.println("Smallest number is " + smallest);
        System.out.println("Largest number is " + largest);
    }
}


/**
 * Write a description of class StopLOOP here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class StopLOOP5
{
    public static void main(String[]args){
        int[] arr = {1,3,5,6,7};
        int EvenValue= 6;
        for(int v=0; v <arr.length;v++){
            if(arr[v] == EvenValue){
                System.out.println("Found " + EvenValue + " at Index " + v);
                break;
            }
        }
    }
}
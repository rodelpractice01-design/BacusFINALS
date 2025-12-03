
/**
 * Write a description of class AverageODD here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class AverageODD6
{
    public static void main(String[]args){
        int[] arr= {7,8,4,2,9,5,11};
        
        int sum = 0;
        int count = 0;
        for (int v = 0; v<arr.length; v++){
            if(arr[v] % 2 != 0 ){
                sum = sum + arr[v];
                count++;
            }
        }
        if(count > 0){
            double average = (double) sum / count;
            System.out.println("Average of odd Numbers: " + average);
            
        }else{
            System.out.println("No odd Numbers Found.");
        }
    }
}
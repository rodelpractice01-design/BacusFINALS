
/**
 * Write a description of class Reffff here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class Reffff1
{
    public static void main(String[]args){
        Scanner mix = new Scanner(System.in);
        int num;
        while(true){
            System.out.print("Enter a number from 1 to 100: ");
            num = mix.nextInt();
            if (num >=1  && num <=100){
                break;
            }
            System.out.println("Invalid Input, Try Again.");
      }
              
      System.out.println(num +(" ")+ "is a Valid Number");
      mix.close();
      
    }
}

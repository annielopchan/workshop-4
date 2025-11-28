import java.util.Scanner;

/**
 * Write a description of class ques2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ques2
{
    public static void main(String[] args){
        System.out.println("Coverage of Scanner class");
        Scanner scan= new Scanner(System.in); 
        System.out.println("Enter a number:");
        int num= scan.nextInt();
        {
            if (num % 2 == 0){
            System.out.println("The number is even");
        }
        else
        {
            System.out.println("The number is odd");
        }
        
        }
    }
}
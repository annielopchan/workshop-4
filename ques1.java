import java.util.Scanner;

/**
 * Write a description of class ques1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ques1
{
    public static void main(String[] args){
        Scanner scan= new Scanner(System.in); 
        System.out.println("Enter a number:");
        int num= scan.nextInt();
        {
            if (num > 65){
            System.out.println("You have passed");
        }
        else
        {
            System.out.println("You have failed");
        }
    }
}
}

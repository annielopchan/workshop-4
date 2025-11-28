import java.util.Scanner;

/**
 * Write a description of class ques7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ques7
{
    public static void main(String[] args){
        Scanner scan= new Scanner(System.in); 
        double A = 0.6;
        double B = 0.4;
        double C = 0.2;
        double D = 0.1;
        double sp; // selling price
        System.out.println("Enter marked price:");
        float mp = scan.nextFloat();
        System.out.println("Enter the discount category: A = 60%\t B = 40%\t C = 20%\t D = 10%\t");
        char category = scan.next().charAt(0);

        switch(category){
            case 'A' :
                sp = mp - (mp * A);
                System.out.println("The selling price is: "+sp);
                break;
            case 'B' :
                sp = mp - (mp * B);
                System.out.println("The selling price is: "+sp);
                break;
            case 'C' :
                sp = mp - (mp * C);
                System.out.println("The selling price is: "+sp);
                break;
            case 'D' :
                sp = mp - (mp * D);
                System.out.println("The selling price is: "+sp);
                break;
            default:
                System.out.println("You chose an invalid discount category!");
                break;
        }
    }
}
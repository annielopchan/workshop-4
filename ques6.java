import java.util.Scanner;

/**
 * Write a description of class ques6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ques6
{
    public static void main(String[] args){
        Scanner scan= new Scanner(System.in); 
        double A = 0.6;
        double B = 0.4;
        double C = 0.2;
        double D = 0.1;
        System.out.println("Enter marked price:");
        float mp = scan.nextFloat();
        System.out.println("Enter a category (A/B/C/D):");
        char category = scan.next().charAt(0); //reads the initial
        
        if(category == 'A'){
            double sp=mp - (mp * A);
            System.out.println("The selling price is :Rs. "+sp);
        }
        else if(category == 'B'){
            double sp=mp - (mp * B);
            System.out.println("The selling price is :Rs. "+sp);
        }
        else if(category == 'C'){
            double sp=mp - (mp * C);
            System.out.println("The selling price is :Rs. "+sp);
        }
        else if(category == 'D'){
            double sp=mp - (mp * D);
            System.out.println("The selling price is :Rs. "+sp);
        }
        }
  }

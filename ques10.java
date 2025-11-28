import java.util.Scanner;

/**
 * Write a description of class ques10 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ques10
{
        public static void main(String[] args){
        Scanner scan= new Scanner(System.in);
        System.out.println("Enter paper size");
        String size=scan.nextLine();
        switch (size)
        {
        case "AO":
            System. out. println("Dimensions of AO: 841 x 1189 mm (33.1 x 46.8 inches)"); 
            break; 
        case "A1":
            System.out.println("Dimensions of Al: 594 x 841 mm (23.4 x 33.1 inches)"); 
            break;
        case "A2":
            System.out.println("Dimensions of A2: 420 x 594 mm (16.5 x 23.4 inches)"); 
            break;
        case "A3":
            System.out.println("Dimensions of A3: 297 x 420 mm (11.7 x 16.5 inches)"); 
            break;
        case "A4":
            System.out.println("Dimensions of A4: 210 x 297 mm (8.3 x 11.7 inches)"); 
            break;
        case "A5":
            System.out.println("Dimensions of A5: 148 x 210 mm (5.8 x 8.3 inches) "); 
            break;
        default:
        System.out.println("Invalid paper size! Please enter AO, Al, A2, A3, A4, or A5.");
        }
    }
}  
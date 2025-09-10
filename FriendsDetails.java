// Create a program to find the youngest friends among 3 Amar, Akbar, and Anthony based on their ages and the tallest among the friends based on their heights
import java.util.Scanner;
public class FriendsDetails {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[3];
        double[] heights = new double[3];
        for (int i = 0; i < 3; i++) {
            System.out.println("Enter details for " + names[i]);
            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            if (age <= 0) {
                System.out.println("Invalid age! Try again.");
                i--;
                continue;
            }
            System.out.print("Enter Height (in cm): ");
            double height = sc.nextDouble();
            if (height <= 0) {
                System.out.println("Invalid height! Try again.");
                i--; 
                continue;
            }
            ages[i] = age;
            heights[i] = height;
        }
        int youngestIndex = 0;
        int tallestIndex = 0;

        for (int i = 1; i < 3; i++) {
            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }
            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }
        System.out.println("\n--- Results ---");
        System.out.println("Youngest Friend: " + names[youngestIndex] +
                " (Age: " + ages[youngestIndex] + ")");
        System.out.println("Tallest Friend: " + names[tallestIndex] +
                " (Height: " + heights[tallestIndex] + " cm)");

        sc.close();
    }
}


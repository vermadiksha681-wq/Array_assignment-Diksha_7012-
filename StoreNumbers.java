// Write a program to store multiple values in an array up to a maximum of 10 or until the user enters a 0 or a negative number. Show all the numbers as well as the sum of all numbers 
import java.util.Scanner;
public class StoreNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        double[] numbers = new double[10];  
        double total = 0.0;                  
        int index = 0;                      

        while (true) {
            System.out.print("Enter a positive number (0 or negative to stop): ");
            double input = scanner.nextDouble();

            
            if (input <= 0) {
                break;
            }
           if (index == 10) {
                System.out.println("Array is full.");
                break;
            }
            numbers[index] = input;
            index++;
        }
        System.out.println("Numbers entered:");
        for (int i = 0; i < index; i++) {
            System.out.println(numbers[i]);
        }
        for (int i = 0; i < index; i++) {
            total += numbers[i];
        }
        System.out.println("Total sum: " + total);
        
        scanner.close();
    }
}

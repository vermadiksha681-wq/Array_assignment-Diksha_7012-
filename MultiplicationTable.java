// Create a program to print a multiplication table of a number.
import java.util.Scanner;
public class MultiplicationTable {
    Scanner sc = new Scanner(System.in);
    void table() {
        System.out.println("Enter a number for multiplication:");
        int num = sc.nextInt();
        int[] table = new int[10];  
        for (int i = 0; i < 10; i++) {
            table[i] = num * (i + 1); 
        }
        System.out.println("Multiplication table of " + num + ":");
        for (int i = 0; i < 10; i++) {
            System.out.println(num + " * " + (i + 1) + " = " + table[i]);
        }
    }
    public static void main(String args[]) {
        MultiplicationTable obj = new MultiplicationTable();
        obj.table();
    }
}



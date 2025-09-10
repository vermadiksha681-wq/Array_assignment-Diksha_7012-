// Write a program to take user input for 5 numbers and check whether a number is positive,  negative, or zero. Further for positive numbers check if the number is even or odd. Finally compare the first and last elements of the array and display if they equal, greater or less
import java.util.Scanner;
public class NumberChecker {
    Scanner sc = new Scanner(System.in);
    int num[]=new int[5];
    void check()
    {
        
        System.out.println("Enter 5 numbers");
        for(int i=0;i<5;i++)
        {
            num[i] = sc.nextInt();
        }
        System.out.println("check number is positive , negative  or zero");
        for(int i=0;i<5;i++){
        if(num[i]>0){
            System.out.println("number" + num[i] + " is positive");
            if(num[i]%2==0){
               System.out.println("number is even");
            }
            else {
                 System.out.println("number is odd");
            }
        }
        else if(num[i]<0){
            System.out.println("number" + num[i] + " is negative");
        
        }
        else {
            System.out.println("number" + num[i] + " is zero");
        }
    }    
}
  void compare(){
        
        int first = num[0];
        int last = num[4];

        if (first == last) {
            System.out.println("First and last numbers are equal.");
        } else if (first > last) {
            System.out.println("First number is greater than the last number.");
        } else {
            System.out.println("First number is less than the last number.");
        }
    }   

public static void main(String args[]) {
    NumberChecker obj = new NumberChecker();
    obj.check();
    obj.compare();
}
}


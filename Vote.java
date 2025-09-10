// Write a program to take user input for the age of all 10 students in a class and check whether the student can vote depending on hisher age is greater or equal to 18.
import java.util.Scanner;
public class Vote {
    Scanner sc = new Scanner(System.in);
    void student(){
       int ages[] = new int[10];
       System.out.println("Enter age of students");
       for(int i=0;i<10;i++) {
         ages[i] = sc.nextInt();
       }
       System.out.println(" students Eligible for vote");
       for(int i=0;i<10;i++) {
         if(ages[i]>18) {
            System.out.println(" students  age " + ages[i] + " Eligible for vote");
         }
         else {
             System.out.println(" students  age " + ages[i] + " cannot Eligible for vote");
         }
       }
    }
    public static void main(String args[]){
        Vote obj = new Vote();
        obj.student();
    }
}
import java.util.*;
public class  Main{
    //class name is always starts with an uppercase letter  to let the other user know that it is a class
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        //sc is a reference variable that points to the Scanner object address
        //Scanner(System.in) it is the constructor , it loads the non static members of that class
    
        int num1= sc.nextInt();
        //identifier is a name given by a programmer used to identify a variable or class or any entity
        //int num2= sc.nextInt();
        //. is the access operator used to access the methods of the class
        //int sum = num1 + num2;

       if (num1%3 == 0 && num1%5 == 0) System.out.println("number is divisible");  
       //if else dont need flower brackets, we need it if we have multiple statements in it
       else{ System.out.println("number is not divisible");
       System.out.println("enter a positive number");}
    }

}
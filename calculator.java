import java.util.*;
public class calculator{
    public static void main(String[] args) {
        Scanner ob=new Scanner(System.in);
        System.out.println("Welcome to the Calculator!");
        System.out.println("Enter first number:");
        double num1=ob.nextDouble();
        System.out.println("Enter second number:");
        double num2=ob.nextDouble();
        System.out.println("Addition: " + (num1 + num2));
    }
}
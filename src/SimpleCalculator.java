import java.util.Scanner;

import javax.naming.spi.DirStateFactory.Result;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Simple Calculator");
        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        System.out.println("Choose the operator : +,-,*,/");
        char operator = sc.next().charAt(0);
        double Result = 0;
        switch (operator) {
            case '+':
                Result = num1 + num2 ;
                break;
            case '-':
                Result = num1 - num2;
                break;
            case '*':
                Result = num1 * num2;
            case '/':
                if (num2 != 0) {
                    Result = num1 / num2;
                 }
                 else {
                    System.out.println("Error : Division by zero is not allowed");
                 
                 return;}
                 break;
                 default :
                 System.out.println("invalid operator");
                 return;
                 
        }
        System.out.println("Result :" +Result );
       sc.close();


    }

    
}




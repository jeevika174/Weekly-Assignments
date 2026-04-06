import java.util.Scanner;
public class week1_q5{
    public static void main(String[] args){
        double num1, num2;
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a 1st number: ");
        num1 = input.nextDouble();
        System.out.print("Enter a 2nd number: ");
        num2 = input.nextDouble();
        double add,sub,mul,div;
        add = num1+num2;
        sub = num1-num2;
        mul = num1*num2;
        div = num1/num2;
        System.out.println("The addition, subtraction, multiplication, and division value of 2 numbers "+ num1 +" and "+ num2 + "is"+ add + ","+sub+","+mul+" and "+div);
    }
} 
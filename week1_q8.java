import java.util.Scanner;
public class week1_q8{
    public static void main(String[] args){
        double salary, bonus, income;
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the salary: ");
        salary = input.nextDouble();
        System.out.print("Enter the bonus: ");
        bonus = input.nextInt();
        income = salary + bonus;
        System.out.println("The total income is "+ income);
    }
} 
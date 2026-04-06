import java.util.Scanner;
public class week1_q7{
    public static void main(String[] args){
        int price, quantity, totalprice;
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the unit price: ");
        price = input.nextInt();
        System.out.print("Enter the quantity: ");
        quantity = input.nextInt();
        totalprice = price * quantity;
        System.out.println("The total price is "+ totalprice);
    }
} 
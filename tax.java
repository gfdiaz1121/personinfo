// Income less than $500: tax rate 10%
// Incomes greater than/equal to $500 and less than $1500: tax rate 15%
// Incomes greater than/equal to $1500 and less than $2500: tax rate 20%
// Incomes greater than/equal to $2500: tax rate 30%
import java.util.Scanner;
public class tax {
    public static void main(String[] args) {
        int tax;
        int income;

        Scanner sc = new Scanner(System.in);  
        System.out.print("Enter Weekly Income: ");
        
        while (!sc.hasNextInt()) {
            System.out.print("Invalid input. Please enter a whole number: ");
            sc.next(); // discard invalid input
        }
    
        income = sc.nextInt();
        tax = getTax(income);
        System.out.print("Your Estimate Tax Witholding will be around $" + tax);



    }

    public static int getTax(int a) {
    if (a < 500) {
        return (int)(a * 0.10);
    } 
    else if (a < 1500) {
        return (int)(a * 0.15);
    } 
    else if (a < 2500) {
        return (int)(a * 0.20);
    } 
    else {
        return (int)(a * 0.30);
    }
}

}

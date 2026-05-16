import java.util.Scanner;

public class BankSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int balance = 1000;

        while(true) {

            System.out.println("\n1.Deposit");
            System.out.println("2.Withdraw");
            System.out.println("3.Check Balance");
            System.out.println("4.Exit");

            int choice = sc.nextInt();

            if(choice == 1) {
                System.out.print("Amount: ");
                int amount = sc.nextInt();
                balance += amount;
                System.out.print("balance: "+balance);
            }

            else if(choice == 2) {
                System.out.print("Amount: ");
                int amount = sc.nextInt();

                if(amount <= balance) {
                    balance -= amount;
                    System.out.print("balance: "+balance);
                }
                else {
                    System.out.println("Insufficient Balance");
                }
            }

            else if(choice == 3) {
                System.out.println("Balance: " + balance);
            }

            else if(choice == 4) {
                break;
            }
        }
        sc.close();
    }
}
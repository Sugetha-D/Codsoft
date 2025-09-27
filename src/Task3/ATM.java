package Task3;
import java.util.Scanner;

//Class to represent a user's bank account
class BankAccount {
 private double balance;

 // Constructor
 public BankAccount(double initialBalance) {
     this.balance = initialBalance;
 }

 // Deposit method
 public void deposit(double amount) {
     if (amount > 0) {
         balance += amount;
         System.out.println("✅ Successfully deposited: ₹" + amount);
     } else {
         System.out.println("❌ Invalid deposit amount!");
     }
 }

 // Withdraw method
 public void withdraw(double amount) {
     if (amount > 0 && amount <= balance) {
         balance -= amount;
         System.out.println("✅ Successfully withdrawn: ₹" + amount);
     } else if (amount > balance) {
         System.out.println("❌ Insufficient balance!");
     } else {
         System.out.println("❌ Invalid withdrawal amount!");
     }
 }

 // Check balance
 public void checkBalance() {
     System.out.println("💰 Current Balance: ₹" + balance);
 }
}

//Class to represent the ATM interface
public class ATM {
 private BankAccount account;
 private int pin = 1234; // Default PIN

 // Constructor
 public ATM(BankAccount account) {
     this.account = account;
 }

 // Method to verify PIN
 private boolean verifyPin(Scanner scanner) {
     int attempts = 3; // Allow 3 attempts
     while (attempts > 0) {
         System.out.print("🔑 Enter your 4-digit PIN: ");
         int enteredPin = scanner.nextInt();
         if (enteredPin == pin) {
             System.out.println("✅ PIN verified successfully!");
             return true;
         } else {
             attempts--;
             System.out.println("❌ Incorrect PIN! Attempts left: " + attempts);
         }
     }
     System.out.println("🚫 Too many failed attempts. Your card is blocked!");
     return false;
 }

 // Show ATM menu
 public void showMenu() {
     Scanner scanner = new Scanner(System.in);

     // First authenticate user
     if (!verifyPin(scanner)) {
         scanner.close();
         return;
     }

     int choice;
     do {
         System.out.println("\n===== ATM Menu =====");
         System.out.println("1. Withdraw Money");
         System.out.println("2. Deposit Money");
         System.out.println("3. Check Balance");
         System.out.println("4. Exit");
         System.out.print("Enter your choice: ");
         choice = scanner.nextInt();

         switch (choice) {
             case 1:
                 System.out.print("Enter withdrawal amount: ₹");
                 double withdrawAmount = scanner.nextDouble();
                 account.withdraw(withdrawAmount);
                 break;
             case 2:
                 System.out.print("Enter deposit amount: ₹");
                 double depositAmount = scanner.nextDouble();
                 account.deposit(depositAmount);
                 break;
             case 3:
                 account.checkBalance();
                 break;
             case 4:
                 System.out.println("👋 Thank you for using the ATM. Goodbye!");
                 break;
             default:
                 System.out.println("❌ Invalid choice! Please try again.");
         }
     } while (choice != 4);

     scanner.close();
 }

 // Main method
 public static void main(String[] args) {
     // Create a BankAccount with initial balance
     BankAccount userAccount = new BankAccount(0);

     // Create ATM object linked with the account
     ATM atm = new ATM(userAccount);

     // Start ATM menu
     atm.showMenu();
 }
}

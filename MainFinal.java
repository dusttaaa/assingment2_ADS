import java.util.LinkedList;
import java.util.Scanner;
import java.util.Stack;
import java.util.Queue;
public class MainFinal {
    public static void main(String[] args) {
        LinkedList<BankAccount> accounts = new LinkedList<>();
        Stack<String> history = new Stack<>();
        Queue<String> billQueue = new LinkedList<>();
        Queue<BankAccount> accountRequests = new LinkedList<>();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Enter Bank");
            System.out.println("2. Enter ATM");
            System.out.println("3. Admin Area");
            System.out.println("4. Exit");
            int mainChoice = scanner.nextInt();
            scanner.nextLine();
            if (mainChoice == 1) {
                while (true) {
                    System.out.println("\n1. Add Account");
                    System.out.println("2. Display Accounts");
                    System.out.println("3. Search by Username");
                    System.out.println("4. Deposit");
                    System.out.println("5. Withdraw");
                    System.out.println("6. Show Last Transaction");
                    System.out.println("7. Undo Last Transaction");
                    System.out.println("8. Add Bill Payment");
                    System.out.println("9. Process Bill");
                    System.out.println("10. Show Bill Queue");
                    System.out.println("11. Request New Account");
                    System.out.println("12. Process Account Request (Admin)");
                    System.out.println("13. Show Pending Requests");
                    System.out.println("14. Exit");
                    System.out.println("15. Show Fixed Array Accounts");
                    int choice = scanner.nextInt();
                    scanner.nextLine();
                    if (choice == 1) {
                        System.out.println("Enter account number: ");
                        int accNum = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Enter username: ");
                        String name = scanner.nextLine();
                        System.out.println("Enter balance: ");
                        double balance = scanner.nextDouble();
                        BankAccount acc = new BankAccount(accNum, name, balance);
                        accounts.add(acc);
                        System.out.println("Account added successfully");
                    } else if (choice == 2) {
                        System.out.println("Accounts List: ");
                        int i = 1;
                        for (BankAccount acc : accounts) {
                            System.out.println(i + ". " + acc.username + " - Balance: " + acc.balance);
                            i++;
                        }
                    } else if (choice == 3) {
                        System.out.print("Enter username to search: ");
                        String searchName = scanner.nextLine();
                        boolean found = false;
                        for (BankAccount acc : accounts) {
                            if (acc.username.equals(searchName)) {
                                System.out.println("Found: " + acc.username + " - Balance: " + acc.balance);
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            System.out.println("Account not found");
                        }
                    } else if (choice == 4) {
                        System.out.print("Enter username: ");
                        String name = scanner.nextLine();
                        boolean found = false;
                        for (BankAccount acc : accounts) {
                            if (acc.username.equals(name)) {
                                System.out.print("Enter deposit amount: ");
                                double amount = scanner.nextDouble();
                                scanner.nextLine();
                                acc.balance += amount;
                                history.push("Deposit " + amount + " to " + acc.username);
                                System.out.println("New balance: " + acc.balance);
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            System.out.println("Account not found");
                        }
                    } else if (choice == 5) {
                        System.out.print("Enter username: ");
                        String name = scanner.nextLine();
                        boolean found = false;
                        for (BankAccount acc : accounts) {
                            if (acc.username.equals(name)) {
                                System.out.print("Enter withdraw amount: ");
                                double amount = scanner.nextDouble();
                                scanner.nextLine();
                                if (acc.balance >= amount) {
                                    acc.balance -= amount;
                                    history.push("Withdraw " + amount + " from " + acc.username);
                                    System.out.println("New balance: " + acc.balance);
                                } else {
                                    System.out.println("Not enough money");
                                }
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            System.out.println("Account not found");
                        }
                    } else if (choice == 6) {
                        if (!history.isEmpty()) {
                            System.out.println("Last Transaction: " + history.peek());
                        } else {
                            System.out.println("No transactions found");
                        }
                    } else if (choice == 7) {
                        if (!history.isEmpty()) {
                            String removed = history.pop();
                            System.out.println("Undo: " + removed + " removed");
                        } else {
                            System.out.println("Nothing to undo");
                        }
                    } else if (choice == 8) {
                        System.out.print("Enter bill name: ");
                        String bill = scanner.nextLine();
                        billQueue.add(bill);
                        System.out.println("Added: " + bill);
                    } else if (choice == 9) {
                        if (!billQueue.isEmpty()) {
                            String processed = billQueue.poll();
                            System.out.println("Processing: " + processed);
                        } else {
                            System.out.println("No bills in queue");
                        }
                    } else if (choice == 10) {
                        if (billQueue.isEmpty()) {
                            System.out.println("Queue is empty");
                        } else {
                            System.out.println("Bill Queue:");
                            for (String bill : billQueue) {
                                System.out.println(bill);
                            }
                        }
                    } else if (choice == 11) {
                        System.out.print("Enter account nummber: ");
                        int accNum = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter username: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter initial balance: ");
                        double balance = scanner.nextDouble();
                        scanner.nextLine();
                        BankAccount request = new BankAccount(accNum, name, balance);
                        accountRequests.add(request);
                        System.out.println("Account request submitted");
                    } else if (choice == 12) {
                        if (!accountRequests.isEmpty()) {
                            BankAccount approved = accountRequests.poll();
                            accounts.add(approved);
                            System.out.println("Account created for: " + approved.username);
                        } else {
                            System.out.println("No pending requests");
                        }
                    } else if (choice == 13) {
                        if (!accountRequests.isEmpty()) {
                            System.out.println("No pending requests");
                        } else {
                            System.out.println("Pending Requests: ");
                            for (BankAccount acc : accountRequests) {
                                System.out.println(acc.username + " - Balance: " + acc.balance);
                            }
                        }
                    } else if (choice == 15) {
                        BankAccount[] fixedAccounts = new BankAccount[3];
                        fixedAccounts[0] = new BankAccount(1, "Albina", 150000);
                        fixedAccounts[1] = new BankAccount(2, "Aidana", 220000);
                        fixedAccounts[2] = new BankAccount(3, "Aruzhan", 300000);
                        System.out.println("Fixed Accounts: ");
                        for (int i = 0; i < fixedAccounts.length; i++) {
                            System.out.println(fixedAccounts[i].username + " - Balance: " + fixedAccounts[i].balance);
                        }
                    } else if (choice == 14) {
                        break;
                    }
                }
            } else if (mainChoice == 2) {
                System.out.print("Enter username: ");
                String name = scanner.nextLine();
                for (BankAccount acc : accounts) {
                    if (acc.username.equals(name)) {
                        System.out.println("1. Check Balance");
                        System.out.println("2. Withdraw");
                        int atmChoice = scanner.nextInt();
                        scanner.nextLine();
                        if (atmChoice == 1) {
                            System.out.println("Balance: " + acc.balance);
                        } else if (atmChoice == 2) {
                            System.out.print("Amount: ");
                            double amount = scanner.nextDouble();
                            scanner.nextLine();
                            if (acc.balance >= amount) {
                                acc.balance -= amount;
                                System.out.println("New balance: " + acc.balance);
                            } else {
                                System.out.println("Not enough money");
                            }
                        }
                    }
                }
            }
            else if (mainChoice == 3) {
                while (true) {
                    System.out.println("\n--- ADMIN ---");
                    System.out.println("1. Process Requests");
                    System.out.println("2. View Bills");
                    System.out.println("3. Back");
                    int adminChoice = scanner.nextInt();
                    scanner.nextLine();
                    if (adminChoice == 1) {
                        if (!accountRequests.isEmpty()) {
                            BankAccount acc = accountRequests.poll();
                            accounts.add(acc);
                            System.out.println("Account created: " + acc.username);
                        } else {
                            System.out.println("No requests");
                        }
                    }
                    else if (adminChoice == 2) {
                        for (String bill : billQueue) {
                            System.out.println(bill);
                        }
                    }
                    else if (adminChoice == 3) {
                        break;
                    }
                }
            }
            else if (mainChoice == 4) {
                System.out.println("Goodbye!");
                break;
            }
        }
    }
}
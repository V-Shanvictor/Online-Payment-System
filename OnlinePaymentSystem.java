import java.util.*;

class User {
    String username;
    String password;
    double balance;
    String[] history = new String[100];
    int historyCount = 0;

    User(String username, String password) {
        this.username = username;
        this.password = password;
        this.balance = 0.0;
    }

    void addHistory(String data) {
        history[historyCount++] = data;
    }
}

public class OnlinePaymentSystem {
    static Scanner sc = new Scanner(System.in);

    static User[] users = new User[100];
    static int userCount = 0;

    public static void main(String[] args) {
        System.out.println("===== ONLINE PAYMENT SYSTEM =====");

        while (true) {
            System.out.println("\n1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    register();
                    break;
                case 2:
                    login();
                    break;
                case 3:
                    System.out.println("Thank you for using the system.");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // REGISTER
    static void register() {
        System.out.print("Create Username: ");
        String uname = sc.nextLine();

        if (findUser(uname) != null) {
            System.out.println("Username already exists!");
            return;
        }

        System.out.print("Create Password: ");
        String pass = sc.nextLine();

        users[userCount++] = new User(uname, pass);
        System.out.println("Registration Successful!");
    }

    // LOGIN
    static void login() {
        System.out.print("Username: ");
        String uname = sc.nextLine();

        System.out.print("Password: ");
        String pass = sc.nextLine();

        User u = findUser(uname);

        if (u == null) {
            System.out.println("User not found!");
            return;
        }

        if (!u.password.equals(pass)) {
            System.out.println("Incorrect password!");
            return;
        }

        System.out.println("\nLogin Successful!");
        dashboard(u);
    }

    // FIND USER METHOD (Array searching)
    static User findUser(String uname) {
        for (int i = 0; i < userCount; i++) {
            if (users[i].username.equals(uname)) {
                return users[i];
            }
        }
        return null;
    }

    // DASHBOARD
    static void dashboard(User u) {
        while (true) {
            System.out.println("\n===== DASHBOARD =====");
            System.out.println("1. View Balance");
            System.out.println("2. Add Money");
            System.out.println("3. Make Payment");
            System.out.println("4. Transaction History");
            System.out.println("5. Logout");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1: 
                    System.out.println("Balance: ?" + u.balance);
                    break;

                case 2: 
                    addMoney(u);
                    break;

                case 3: 
                    makePayment(u);
                    break;

                case 4: 
                    showHistory(u);
                    break;

                case 5:
                    System.out.println("Logged out.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // ADD MONEY
    static void addMoney(User u) {
        System.out.print("Enter amount: ");
        double amt = sc.nextDouble();

        if (amt <= 0) {
            System.out.println("Invalid amount!");
            return;
        }

        u.balance += amt;
        u.addHistory("Added ?" + amt);

        System.out.println("Money added successfully!");
    }

    // MAKE PAYMENT
    static void makePayment(User u) {
        System.out.print("Enter recipient username: ");
        String recName = sc.nextLine();

        User recipient = findUser(recName);

        if (recipient == null) {
            System.out.println("Recipient not found!");
            return;
        }

        System.out.print("Enter amount: ");
        double amt = sc.nextDouble();

        if (amt <= 0) {
            System.out.println("Invalid amount!");
            return;
        }

        if (u.balance < amt) {
            System.out.println("Insufficient balance!");
            return;
        }

        u.balance -= amt;
        recipient.balance += amt;

        u.addHistory("Paid ?" + amt + " to " + recName);
        recipient.addHistory("Received ?" + amt + " from " + u.username);

        System.out.println("Payment Successful!");
    }

    // SHOW HISTORY
    static void showHistory(User u) {
        if (u.historyCount == 0) {
            System.out.println("No transactions yet.");
            return;
        }

        System.out.println("===== TRANSACTION HISTORY =====");
        for (int i = 0; i < u.historyCount; i++) {
            System.out.println(u.history[i]);
        }
    }
}

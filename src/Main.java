import java.sql.*;
import java.util.Scanner;

public class Main {
    static final String URL = "jdbc:mysql://localhost:3306/bank";
    static final String USER = "root";
    static final String PASS = "ANKITA@12126"; // Yaha apna MySQL password dalo

    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(URL, USER, PASS);
            Scanner sc = new Scanner(System.in);
            int choice;

            do {
                System.out.println("\n--- BANK MANAGEMENT SYSTEM ---");
                System.out.println("1. Create Account");
                System.out.println("2. View All Accounts");
                System.out.println("3. Deposit Money");
                System.out.println("4. Withdraw Money");
                System.out.println("5. Check Balance");
                System.out.println("6. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                if (choice == 1) {
                    System.out.print("Enter Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();
                    System.out.print("Enter Initial Balance: ");
                    double bal = sc.nextDouble();
                    String q = "INSERT INTO accounts(name, balance) VALUES(?, ?)";
                    PreparedStatement ps = con.prepareStatement(q);
                    ps.setString(1, name);
                    ps.setDouble(2, bal);
                    ps.executeUpdate();
                    System.out.println("Account Created Successfully!");

                } else if (choice == 2) {
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery("SELECT * FROM accounts");
                    System.out.println("Acc No | Name | Balance");
                    while (rs.next()) {
                        System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " + rs.getDouble(3));
                    }

                } else if (choice == 3) {
                    System.out.print("Enter Account No: ");
                    int acc = sc.nextInt();
                    System.out.print("Enter Amount to Deposit: ");
                    double amt = sc.nextDouble();
                    String q = "UPDATE accounts SET balance = balance + ? WHERE account_no = ?";
                    PreparedStatement ps = con.prepareStatement(q);
                    ps.setDouble(1, amt);
                    ps.setInt(2, acc);
                    ps.executeUpdate();
                    System.out.println("Deposited Successfully!");

                } else if (choice == 4) {
                    System.out.print("Enter Account No: ");
                    int acc = sc.nextInt();
                    System.out.print("Enter Amount to Withdraw: ");
                    double amt = sc.nextDouble();
                    String q = "UPDATE accounts SET balance = balance - ? WHERE account_no = ?";
                    PreparedStatement ps = con.prepareStatement(q);
                    ps.setDouble(1, amt);
                    ps.setInt(2, acc);
                    ps.executeUpdate();
                    System.out.println("Withdrawn Successfully!");

                } else if (choice == 5) {
                    System.out.print("Enter Account No: ");
                    int acc = sc.nextInt();
                    String q = "SELECT * FROM accounts WHERE account_no = ?";
                    PreparedStatement ps = con.prepareStatement(q);
                    ps.setInt(1, acc);
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) {
                        System.out.println("Name: " + rs.getString(2) + " Balance: " + rs.getDouble(3));
                    } else {
                        System.out.println("Account Not Found!");
                    }
                }

            } while (choice != 6);
            System.out.println("Thank You!");
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
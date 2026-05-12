import java.sql.*;
import java.util.Scanner;


public class bankAccount {
        static final String url = "jdbc:mysql://localhost:3306/bankingSystem";
        static final String user = "root";
        static final String pass = "root1234";
    public static void main(String[] args){ 
        Connection con = null;
        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

                // ✅ Create connection ONCE
                con = DriverManager.getConnection(url, user, pass);
                System.out.println("✅ Connected to Database Successfully");

            while (true) {
                System.out.println("\n1 -> Add New Account");
                System.out.println("2 -> Account Details");
                System.out.println("3 -> Amount Deposit");
                System.out.println("4 -> Amount Withdraw");
                System.out.println("5 -> Exit");
                System.out.print("Select Option: ");

                int select = sc.nextInt();

                switch (select) {
                    case 1:
                        addNewAccount(sc, con);   // ✅ pass connection con to methods
                        break;
                    case 2:
                        searchAccountNo(sc, con);    
                        break;
                    case 3:
                        deposite(sc, con);
                        break;
                    case 4:
                        withdraw(sc, con);
                        break;
                    case 5:
                        System.out.println("Thank You");
                        con.close();   // ✅ close here
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid choice");
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void addNewAccount(Scanner sc , Connection con){
        System.out.println("Enter Account Details:");
        try{
        System.out.print("Enter Name:");
        sc.nextLine();
        String name = sc.nextLine();

        System.out.print("Enter Phone Number (Account No):");
        String accountno = sc.nextLine();
        System.out.print("Enter Balance:");
        int balance = sc.nextInt();
        String checkQuery = "SELECT * FROM accounts WHERE accountno = '"+accountno+"'";
        ResultSet rs = con.createStatement().executeQuery(checkQuery);
        if(rs.next()){
            System.out.println("Account Number Already Exists:");
            return;
        }

        String insertQuery = "INSERT INTO accounts(name, accountno , balance) VALUES(?,?,?)";
        PreparedStatement insertStmt = con.prepareStatement(insertQuery);
        insertStmt.setString(1,name);
        insertStmt.setString(2,accountno);
        insertStmt.setInt(3,balance);
        int row = insertStmt.executeUpdate();
        if(row > 0){
            System.out.println("Account Added Successfully");
        }
        }catch(Exception e){
            System.out.println("Error: "+e.getMessage());
        }    
    }

    static void searchAccountNo(Scanner sc , Connection con){

        try{
            System.out.print("Enter Account No or Phone No: ");
            String no = sc.nextLine();
            String searchQuery = "SELECT * FROM accounts WHERE accountno = '"+no+"'";
            ResultSet rs = con.createStatement().executeQuery(searchQuery);
            if(rs.next()){
                System.out.println("Accounts Details: ");
                System.out.println("Name: "+rs.getString("name"));
                System.out.println("Account No: "+rs.getString("accountno"));
                System.out.println("Balance: "+rs.getInt("balance"));
                
            }else{
                System.out.println("Account Not Found");
            }
        }catch(Exception e){
            System.out.println("Error: "+e.getMessage());
        }    
    }
    static void withdraw(Scanner sc , Connection con){
        try{
            System.out.println("Enter Account Numbers");
            String no = sc.next();
            String withdrawQuery = "SELECT * FROM accounts WHERE accountno = '"+no+"'";
            ResultSet rs = con.createStatement().executeQuery(withdrawQuery);
            if(rs.next()){
                System.out.println("Enter Amount to Withdraw");
                int amount = sc.nextInt();
                int currentBalance = rs.getInt("balance");
                if(amount > currentBalance){
                    System.out.println("Insufficient Balance");
                    return;
                }
                int newBalance = currentBalance - amount;
                String updateQuery = "UPDATE accounts SET balance = ? WHERE accountno = ?";
                PreparedStatement updateStmt = con.prepareStatement(updateQuery);
                updateStmt.setInt(1, newBalance);
                updateStmt.setString(2, no);
                int row = updateStmt.executeUpdate();
                if(row > 0){
                    System.out.println("Amount Withdrawn Successfully. New Balance: " + newBalance);
                }
            }
            System.out.println("Account Not Found");
        }catch(Exception e){
            System.out.println("Error: "+e.getMessage());
        }
    }
    static void deposite(Scanner sc , Connection con){
        try{
        System.out.println("Enter Account Number");
        String no = sc.next();
        String searchQuery = "SELECT * FROM accounts WHERE accountno = '"+no+"'";
        ResultSet rs = con.createStatement().executeQuery(searchQuery);
        if(rs.next()){
            System.out.println("Enter Amount to Deposit");
            int amount = sc.nextInt();
            int currentBalance = rs.getInt("balance");
            int newBalance = currentBalance + amount;
            String updateQuery = "UPDATE accounts SET balance = ? WHERE accountno = ?";
            PreparedStatement updateStmt = con.prepareStatement(updateQuery);
            updateStmt.setInt(1, newBalance);
            updateStmt.setString(2, no);
            int row = updateStmt.executeUpdate();
            if(row > 0){
                System.out.println("Amount Deposited Successfully. New Balance: " + newBalance);
            }
        }else{
            System.out.println("Account Not Found");
        }
        }catch(Exception e){
            System.out.println("Error: "+e.getMessage());
        }
    }
}

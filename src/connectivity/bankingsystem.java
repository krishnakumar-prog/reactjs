package connectivity;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
public class bankingsystem {
	static Scanner sc=new Scanner(System.in);
	public static void registeruser(Connection con) throws SQLException{
		String query="insert into user(name,email,pin) values(?,?,?)";
		System.out.println("Enter the name: ");
		String name=sc.next();
		System.out.println("Enter the email: ");
		String email=sc.next();
		System.out.println("Enter the pin: ");
		int pin=sc.nextInt();
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1, name);
		ps.setString(2, email);
		ps.setInt(3, pin);
		int rows=ps.executeUpdate();
		if(rows>0) {
			System.out.println("Registerd succesfully");
		}
	}
	public static void createaccount(Connection con) throws SQLException {
		String query="insert into accounts(name,email,pin,balance) values(?,?,?,?)";
		System.out.println("Enter the name: ");
		String name=sc.next();
		System.out.println("Enter the email: ");
		String email=sc.next();
		System.out.println("Enter the pin: ");
		int pin=sc.nextInt();
		System.out.println("Enter the balance: ");
		int balance=sc.nextInt();
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1, name);
		ps.setString(2, email);
		ps.setInt(3, pin);
		ps.setInt(4, balance);
		int rows=ps.executeUpdate();
		if(rows>0) {
			System.out.println("account created");
			String query1="select accountnumber from accounts where email=?";
			PreparedStatement ps1=con.prepareStatement(query1);
			ps1.setString(1, email);
			ResultSet rs=ps1.executeQuery();
			rs.next();
			System.out.println("Account number: "+rs.getInt(1));
	}
	}
	public static void loginaccount(Connection con) throws SQLException {
		System.out.println("Enter the mail id: ");
		String email=sc.next();
		System.out.println("Enter the pin: ");
		int pin=sc.nextInt();
		String query1="select*from user where email=? and pin=?";
		PreparedStatement ps1=con.prepareStatement(query1);
		ps1.setString(1, email);
		ps1.setInt(2, pin);
		ResultSet rs=ps1.executeQuery();
		if(rs.next()) {
			System.out.println("logged in succesfully");
			int choice;
			do {
			System.out.println("Enter choice: 1.credit 2.debit 3.transer 4.check balance 5.exit");
		    choice=sc.nextInt();
		    switch(choice){
		    case 1:{
		    	creditamount(con, email,pin);
		    	break;
		    }
		    case 2:{
		    	debitamount(con, email,pin);
		    	break;
		    }
		    case 3:{
		    	transferamount(con, email,pin);
		    	break;
		    }
		    case 4:{
		    	checkbalance(con, email,pin);
		    	break;
		    }
		    case 5:{
		    	System.out.println("logout");
		    }
		    }
			}while(choice!=5);
		}
		else {
			System.out.println("password or username is wrong");
		}
	}
public static void creditamount(Connection con, String email, int pin) throws SQLException {
    System.out.println("Enter amount to credit: ");
    int amount = sc.nextInt();
    String query = "update accounts set balance = balance + ? where email=? and pin=?";
    PreparedStatement ps = con.prepareStatement(query);
    ps.setInt(1, amount);
    ps.setString(2, email);
    ps.setInt(3, pin);
    int rows=ps.executeUpdate();
    if (rows>0) {
        System.out.println("Amount credited successfully");
    } else {
        System.out.println("account not found");
    }
}
public static void debitamount(Connection con, String email, int pin) throws SQLException {
    System.out.println("Enter amount to debit: ");
    int amount = sc.nextInt();
    String query3 = "select balance from accounts where email=? and pin=?";
    PreparedStatement ps1 = con.prepareStatement(query3);
    ps1.setString(1, email);
    ps1.setInt(2, pin); 
    ResultSet rs = ps1.executeQuery();
    if (rs.next()) {
        int balance = rs.getInt(1);
            String query4 = "update accounts set balance = balance - ? where email=? and pin=?";
            PreparedStatement ps=con.prepareStatement(query4);
            ps.setInt(1, amount);
            ps.setString(2, email);
            ps.setInt(3, pin); 
            int rows = ps.executeUpdate();
            if (rows>0) {
                System.out.println("Amount debited successfully");
    } else {
        System.out.println("Account not found or invalid pin");
    }
    }
}
public static void transferamount(Connection con, String email, int pin) throws SQLException {
    System.out.println("account to be transfered to: ");
    String transeemail = sc.next();
    System.out.println("amount to be transfered: ");
    int transeamount = sc.nextInt();
    String query1 = "update accounts set balance = balance - ? where email=? and pin=?";
    PreparedStatement ps1 = con.prepareStatement(query1);
    ps1.setInt(1, transeamount);
    ps1.setString(2, email);
    ps1.setInt(3, pin);
    String query2 = "update accounts set balance = balance + ? where email=?";
    PreparedStatement ps2 = con.prepareStatement(query2);
    ps2.setInt(1, transeamount);
    ps2.setString(2, transeemail); 
    ps1.executeLargeUpdate();
    ps2.executeLargeUpdate();
}
public static void checkbalance(Connection con, String email, int pin) throws SQLException {
    String query6 = "select balance from accounts where email=? and pin=?";
    PreparedStatement ps = con.prepareStatement(query6);
    ps.setString(1, email);
    ps.setInt(2, pin);
    ResultSet rs = ps.executeQuery();
    if (rs.next()) {
        System.out.println("Current Balance: " + rs.getInt(1));
    } else {
        System.out.println("Account not found or invalid pin");
    }
}


	public static void loginuser(Connection con) throws SQLException {
		System.out.println("Enter the mail id: ");
		String email=sc.next();
		System.out.println("Enter the pin: ");
		int pin=sc.nextInt();
		String query="select*from user where email=? and pin=?";
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1, email);
		ps.setInt(2, pin);
		ResultSet rs=ps.executeQuery();
		if(rs.next()) {
			System.out.println("logged in succesfully");
			int choice;
			do {
			System.out.println("Enter choice: 1.create account 2.login to account 3.logout");
		    choice=sc.nextInt();
		    switch(choice){
		    case 1:{
		    	createaccount(con);
		    	break;
		    }
		    case 2:{
		    	loginaccount(con);
		    	break;
		    }
		    case 3:{
		    	System.out.println("Thank You");
		    }
		    }
			}while(choice!=3);
		}
		else {
			System.out.println("password or username is wrong");
		}
	}
	public static void main(String[]args) {
		int choice;
		String url="jdbc:mysql://localhost:3306/bankingsystem";
		String username="root";
		String password="tiger";
		Connection con;
		try {
		  con=DriverManager.getConnection(url,username,password);
		do {
			System.out.println("Enter the choice:  1.Register 2.Login 3.Exit");
			choice=sc.nextInt();
				switch(choice) {
				case 1:{
					registeruser(con);
					break;
				}
				case 2:{
					loginuser(con);
					break;
				}
				case 3:{
				System.out.println("Thank You");
				}
				}
				}while(choice!=3);
		} catch (Exception e) {
        System.out.println(e);
    }
		}
	}


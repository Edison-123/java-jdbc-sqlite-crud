package database;

import java.sql.*;
import java.util.Scanner;

public class databasemanagement {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        Connection c = null;

        try {
            Class.forName("org.sqlite.JDBC");
            c = DriverManager.getConnection("jdbc:sqlite:info.db");
            System.out.println("Connected Successfully");

            System.out.println("1. Add\n2. Selection\n3. Deletion");

            int processIndex = reader.nextInt();
            reader.nextLine(); // clear leftover newline after nextInt()
            Statement stmt = c.createStatement();

            switch (processIndex) {

            case 1:
                System.out.print("Enter username: ");
                String userName = reader.nextLine();

                System.out.print("Enter password: ");
                String password = reader.nextLine();

                // Use PreparedStatement (safer and avoids SQL errors)
                String SQLAdd = "insert into admins(userName,Password) values('"+userName+"','"+password+"')";

                stmt.executeUpdate(SQLAdd);
                c.commit();
                System.out.println("Executed Successfully");
                stmt.close();
                c.close();
                break;
                
            case 2:
            	String sqlRead = "select * from admins";
            	ResultSet rs = stmt.executeQuery(sqlRead);
            	while(rs.next()) {
            		int id = rs.getInt("id");
            		String username = rs.getString("userName");
            		String pass = rs.getString("Password");
            		System.out.println(id+" "+username+" "+pass);
            	}
            	rs.close();
            	stmt.close();
            	break;

            case 3:
            	System.out.print("Enter IDNO: ");
                int I = reader.nextInt();
          // Use PreparedStatement (safer and avoids SQL errors)
                String SQLDel = "delete from admins where id="+I;

                stmt.executeUpdate(SQLDel);
                System.out.println("Executed Successfully");
                stmt.close();
                c.close();
                break;
            	
            default:
                System.out.println("No operation selected.");
                break;
            }
        }

        catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }
        reader.close();
    }
}

package eventmanagementsystem;

import java.sql.Connection;
import java.sql.DriverManager;

public class EventManagementSystem {

    public static void main(String[] args) {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/event_management_system",
                "root",
                "root123"
            );

            System.out.println("Database Connected Successfully");

        } catch (Exception e) {

            System.out.println(e);

        }

    }

}
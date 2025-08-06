package utilities;

import java.sql.*;

public class JDBCTest1 {
    public static void main(String[] args) throws SQLException {
        // 1) Connection
        // 2) Statement
        // 3) ResultSet

        Connection connection = DriverManager.getConnection(
                // URL, username, password
                "jdbc:postgresql://localhost:5432/HR_production",
                "postgres",
                "ADMIN"
        );

        Statement statement = connection.createStatement();
        ResultSet rs = statement.executeQuery("select * from countries");

        rs.next(); // point to the first row

        ResultSetMetaData rsMeta = rs.getMetaData();
        System.out.println(rsMeta.getColumnCount());
        System.out.println(rsMeta.getColumnName(1));
        System.out.println(rsMeta.getColumnName(2));
        System.out.println(rs.getString(rsMeta.getColumnName(2)));

        for(int i = 1; i <= rsMeta.getColumnCount(); i++){
            System.out.println(rsMeta.getColumnName(i));
        }

        System.out.println("_________________________________________________________________________________________");

        while(rs.next()){
            for(int columnNumber = 1; columnNumber <= rsMeta.getColumnCount(); columnNumber++){
                String columnName = rsMeta.getColumnName(columnNumber);
                System.out.println(columnName + ": " + rs.getString(columnName));

            }
            System.out.println("____________________________________________________________________________________");
        }

    }
}

package com.satyam;

import java.sql.*;

public class jdbc_connectivite {

    public static void main(String[] args) {
        try {
//			
            Class.forName("com.mysql.cj.jdbc.Driver");
//				
            Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/test", "root", "Satyam@127");

            Statement st = c.createStatement();

            st.executeUpdate("insert into new_table values(101,'Raja singh  ',102,12)");
            st.executeUpdate("insert into new_table values(102,'Anurag verma ',200,16)");

            System.out.println("Success");

            c.close();
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("ID already exiert");
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

}

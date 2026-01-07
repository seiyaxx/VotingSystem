/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.votingsystem;
/**
 *
 * @author Judel Nocidal
 */
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/voting_system",
                "root",
                ""   // XAMPP default password is empty
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication15;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
public class JavaApplication15 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String usuario = "root";
        String password = ""; 
        String url = "jdbc:mysql://localhost:3306/morefilms1.0";
        
        Connection conexion;
        Statement statement;
        ResultSet rs;
        
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(JavaApplication15.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        try {
            conexion=DriverManager.getConnection(url,usuario,password);
            statement=conexion.createStatement();
            rs=statement.executeQuery("select * from users");
            while(rs.next()){
                System.out.println(rs.getInt("id")+":"+rs.getString("username"));   
            
            }
            //Insert
            /*statement.executeUpdate("INSERT INTO `users` (`id`, `username`, `pasword`) VALUES ('3153', 'Lola', '123');");
            System.out.println("");
            rs = statement.executeQuery("select * from users");
            while(rs.next()){
            System.out.println(rs.getString("username"));
            }/*/
            /*statement.executeUpdate("UPDATE `users` SET `username`='pedro' WHERE `id`='3153'");
            System.out.println("");
            rs = statement.executeQuery("select * from users");
            while(rs.next()){
            System.out.println(rs.getString("username"));
            }/*/
            statement.executeUpdate("DELETE FROM `users` WHERE `id`='3153'");
            System.out.println("");
            rs = statement.executeQuery("select * from users");
            while(rs.next()){
            System.out.println(rs.getString("username"));
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(JavaApplication15.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}
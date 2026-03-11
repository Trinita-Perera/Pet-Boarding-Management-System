/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codes;
import java.sql.*;

/**
 *
 * @author sanchi
 */
public class DBconnect {
    public static Connection getCon(){
        try{
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/petboardingandgrooming?useSSL=false", "root", "");
            return con;
        }
        catch(Exception e){
            return null;
        }
    }
}

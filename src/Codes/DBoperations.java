/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codes;

import javax.swing.JOptionPane;
import java.sql.*;
/**
 *
 * @author sanchi
 */
public class DBoperations {
    public static void setDataorDelete(String Query, String msg){
        try{
            Connection con = DBconnect.getCon();
            Statement st = con.createStatement();
            st.executeUpdate(Query);
            
            if(!msg.equals(""))
                JOptionPane.showMessageDialog(null, msg);
            
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null, e, "Message", JOptionPane.ERROR_MESSAGE);
        }
    }
}

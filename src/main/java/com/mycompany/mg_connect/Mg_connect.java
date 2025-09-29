/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mg_connect;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author CL3-PC03
 */
public class Mg_connect {

    public static Connection conn(){
        
        try{
            String url = "jdbc:ucanaccess//C:/Users//CL3-PC03/Documents//Database_MG";
            Connection conn = DriverManager.getConnection(url);
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, e);
        }
        return null;
    
    }
}

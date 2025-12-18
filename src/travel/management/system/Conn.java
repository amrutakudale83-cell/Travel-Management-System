package travel.management.system;

import java.sql.Connection;
import java.sql.*;
import java.sql.SQLException;

public class Conn {
    
    Connection c;
    Statement s;
    Conn(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/travelmanagementsystem","root","amruta");    
            s = c.createStatement();
            System.out.println("Database Connected SucceFully!");
        }catch(Exception e){
            e.printStackTrace();
            
        }
        
        
    }
    
    public static void main(String[] args){
        new Conn();
    } 
    
    
}

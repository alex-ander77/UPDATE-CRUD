package org.example.update;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String url = "jdbc:postgresql://localhost:5432/App";
    private static final String user = "postgres";
    private static final String pass = "Pocoyoxd2003";

    public static Connection getConexion() throws SQLException{
        return DriverManager.getConnection(url, user, pass);
    }

    public static void main(String []args){
        try{
            Connection con = Conexion.getConexion();
            if(con != null){
                System.out.println("Conexion conrrecta");
            }
            con.close();
        }catch (SQLException e){
            System.out.println("Conexion Incorrecta");
            e.printStackTrace();
        }
    }
}

package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDestino {
    private static ConexionDestino instance;
    private static Connection conexionBD;
    private final String url= "jdbc:sqlite:playstation2.db";
    private final String usuario = "root";
    private final String password = "root";

    private ConexionDestino() throws SQLException {
        try {
            conexionBD = DriverManager.getConnection(url,usuario,password);
        }catch (Exception e){

        }
    }

    public static Connection getConexionBD(){
        try{
            if (instance == null){
                instance = new ConexionDestino();
            }
        }catch (Exception e){

        }
        return conexionBD;
    }
}



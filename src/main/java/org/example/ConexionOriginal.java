package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionOriginal {
        private static ConexionOriginal instance;
        private static Connection conexionBD;
        private final String url= "jdbc:sqlite:gamecube.db";
        private final String usuario = "root";
        private final String password = "root";

        private ConexionOriginal() throws SQLException {
            try {
                conexionBD = DriverManager.getConnection(url,usuario,password);
            }catch (Exception e){
                e.printStackTrace();
            }
        }

        public static Connection getConexionBD(){
            try{
                if (instance == null){
                    instance = new ConexionOriginal();
                }
            }catch (Exception e){
                e.printStackTrace();
            }
            return conexionBD;
        }
    }



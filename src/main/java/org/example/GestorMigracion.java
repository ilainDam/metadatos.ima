package org.example;

import java.sql.*;
import java.util.List;

public class GestorMigracion {

    public static void crearTablas(Connection conOriginal, Connection conDestino) throws SQLException {
        DatabaseMetaData metaDatos = conOriginal.getMetaData();
        ResultSet tablas = metaDatos.getTables(null,null,"Juego_GameCube",null);
        StringBuilder sentenciaSQL=new StringBuilder("CREATE TABLE IF NOT EXISTS " + tablas.getString("TABLE_NAME") + " (");
        while (tablas.next()){
            ResultSet columna = metaDatos.getColumns(null,null,tablas.getString("TABLE_NAME"),null);
            while (columna.next()){
                sentenciaSQL.append(columna.getString("COLUMN_NAME")).append(" ");
                sentenciaSQL.append(columna.getString("TYPE_NAME")).append(" ");
                if (columna.getInt("NULLABLE") == 0) {
                    sentenciaSQL.append("not null ");
                }
                if (columna.getString("COLUMN_DEF")!=null){
                    sentenciaSQL.append(columna.getString("COLUMN_DEF")).append(" ");
                }
                sentenciaSQL.append(",");
            }
            sentenciaSQL= new StringBuilder(sentenciaSQL.substring(0, sentenciaSQL.length()-1)+")");
            System.out.println(sentenciaSQL);
            }

    }
    public static void pasarDatos(Connection conOriginal, Connection conDestino){




    }

}

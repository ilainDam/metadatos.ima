package org.example;

import java.sql.*;

public class GestorMigracion {

    public static void crearTablas(Connection conOriginal, Connection conDestino) throws SQLException {
        DatabaseMetaData metaDatos = conOriginal.getMetaData();
        ResultSet tablas = metaDatos.getTables(null,null,"Juego_GameCube",null);
        //recorrer tabla

        while (tablas.next()){
            StringBuilder sentenciaSQL=new StringBuilder("CREATE TABLE IF NOT EXISTS " + tablas.getString("TABLE_NAME") + " (");
            ResultSet columna = metaDatos.getColumns(null,null,tablas.getString("TABLE_NAME"),null);

            //recorrer columnas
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
            sentenciaSQL= new StringBuilder(sentenciaSQL.substring(0, sentenciaSQL.length()-1));

            //llaves primarias
            ResultSet pk = metaDatos.getPrimaryKeys(null, null, tablas.getString("TABLE_NAME"));
            StringBuilder llavesPrimarias = new StringBuilder();
            while (pk.next()) {
                llavesPrimarias.append(pk.getString("COLUMN_NAME")).append(",");
            }
            if (!llavesPrimarias.isEmpty()){
                sentenciaSQL.append(", PRIMARY KEY(").append(llavesPrimarias);
                sentenciaSQL= new StringBuilder(sentenciaSQL.substring(0, sentenciaSQL.length()-1)+"))");
            }else {
                sentenciaSQL.append(")");
            }
            Statement st = conDestino.createStatement();
            st.executeUpdate(sentenciaSQL.toString());
            st.close();
            }

    }
    public static void pasarDatos(Connection conOriginal, Connection conDestino) throws SQLException {

        Statement stO = conOriginal.createStatement();
        ResultSet rs = stO.getResultSet();
        ResultSetMetaData rsmt = rs.getMetaData();
    }

}

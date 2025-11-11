package org.example;

import java.sql.*;
import java.util.List;

public class GestorMigracion {

    public static void crearTablas(Connection conOriginal, Connection conDestino) throws SQLException {
        DatabaseMetaData metaDatos = conOriginal.getMetaData();
        Statement st = conDestino.createStatement();
        ResultSet tablas = metaDatos.getTables(null, null, "%", new String[]{"TABLE"});
        StringBuilder sentenciaSQL = null;
        while (tablas.next()) {
            sentenciaSQL = new StringBuilder("CREATE TABLE IF NOT EXISTS " + tablas.getString("TABLE_NAME") + " (");
            ResultSet columna = metaDatos.getColumns(null, null, tablas.getString("TABLE_NAME"), null);
            while (columna.next()) {
                sentenciaSQL.append(columna.getString("COLUMN_NAME")).append(" ");
                sentenciaSQL.append(columna.getString("TYPE_NAME")).append(" ");
                if (columna.getInt("NULLABLE") == 0) {
                    sentenciaSQL.append("not null ");
                }
                if (columna.getString("COLUMN_DEF") != null) {
                    sentenciaSQL.append(columna.getString("COLUMN_DEF")).append(" ");
                }
                sentenciaSQL.append(",");
            }
            sentenciaSQL = new StringBuilder(sentenciaSQL.substring(0, sentenciaSQL.length() - 1));
            //llaves primarias
            ResultSet pk = metaDatos.getPrimaryKeys(null, null, tablas.getString("TABLE_NAME"));
            StringBuilder llavesPrimarias = new StringBuilder();
            while (pk.next()) {
                llavesPrimarias.append(pk.getString("COLUMN_NAME")).append(",");
            }
            if (!llavesPrimarias.isEmpty()) {
                sentenciaSQL.append(", PRIMARY KEY(").append(llavesPrimarias);
                sentenciaSQL = new StringBuilder(sentenciaSQL.substring(0, sentenciaSQL.length() - 1) + "))");
            } else {
                sentenciaSQL.append(")");
            }
            st.executeUpdate(sentenciaSQL.toString());
        }
    }
    public static void pasarDatos(Connection conOriginal, Connection conDestino) throws SQLException {
        Statement st = conOriginal.createStatement();
        ResultSet rs = st.executeQuery("select * from Juego_GameCube");
        PreparedStatement ps = conDestino.prepareStatement(
                "INSERT INTO Juego_GameCube VALUES (?, ?, ?, ?, ?, ?, ?)"
        );
        try {
            while (rs.next()){
                ps.setInt(1, rs.getInt(1));
                ps.setString(2, rs.getString(2));
                ps.setString(3, rs.getString(3));
                ps.setString(4, rs.getString(4));
                ps.setString(5, rs.getString(5));
                ps.setString(6, rs.getString(6));
                ps.setString(7, rs.getString(7));
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            rs.close();
            st.close();
            ps.close();
        }


    }

}

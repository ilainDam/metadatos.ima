package org.example;

import java.sql.*;

public class GestorBBDD {

    public static void insertarJuego(Juego j) throws SQLException {
        Connection con = ConexionDestino.getConexionBD();
        String sql = "INSERT INTO Juego_GameCube VALUES (?, ?, ?, ?, ?, ?, ?)";
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            con.setAutoCommit(false);
            ps.setInt(1, j.getId_game());
            ps.setString(2, j.getTitle());
            ps.setString(3, j.getDeveloper());
            ps.setString(4, j.getPublisher());
            ps.setString(5, j.getEurope_pal());
            ps.setString(6, j.getJapan());
            ps.setString(7, j.getNorth_america());
            ps.executeUpdate();
            if (j.getTitle().equalsIgnoreCase("god of war")) {
                con.rollback();
                System.out.println("No puedes insertar un god of war");
            } else {
                con.commit();
            }
        } catch (SQLException e) {
            try {
                con.rollback();
            } catch (Exception E) {
                e.printStackTrace();
            }
        } finally {
            con.setAutoCommit(true);
        }
    }
    public static void modificarJuego(Juego j,int idModificar) throws SQLException {
        Connection con = ConexionDestino.getConexionBD();
        String sql = "UPDATE Juego_GameCube SET title = ?, developer = ?, publisher = ?, europe__pal = ?, japan = ?, north_america = ? WHERE id_game = ?";
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            con.setAutoCommit(false);
            ps.setString(1, j.getTitle());
            ps.setString(2, j.getDeveloper());
            ps.setString(3, j.getPublisher());
            ps.setString(4, j.getEurope_pal());
            ps.setString(5, j.getJapan());
            ps.setString(6, j.getNorth_america());
            ps.setInt(7, idModificar);
            ps.executeUpdate();
            if (j.getPublisher().equalsIgnoreCase("sony")) {
                con.rollback();
                System.out.println("No puedes insertar un juego de Sony");
            } else {
                con.commit();
            }
        } catch (Exception e) {
            e.printStackTrace();
            try {
                con.rollback();
            } catch (Exception E) {
            }
        } finally {
            con.setAutoCommit(true);
        }
    }
    public static void juegosPorCompania() throws SQLException {
        Connection con = ConexionDestino.getConexionBD();
        String sql = "SELECT publisher, COUNT(*) AS num_juegos FROM Juego_GameCube GROUP BY publisher";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                System.out.println("Publisher " + rs.getString("publisher") + " Número de juegos " + rs.getInt("num_juegos"));
            }
    }
}

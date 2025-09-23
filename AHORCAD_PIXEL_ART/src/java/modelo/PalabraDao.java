package modelo;

import config.conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PalabraDao {
    Connection con;
    conexion cn = new conexion();
    PreparedStatement ps;
    ResultSet rs;

    public List<Palabra> listar() {
        List<Palabra> lista = new ArrayList<>();
        String sql = "SELECT * FROM palabra";
        try {
            con = cn.Conexion();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Palabra p = new Palabra();
                p.setIntcodigoPalabra(rs.getInt("intcodigoPalabra"));
                p.setPalabra(rs.getString("palabra"));
                p.setPista1(rs.getString("pista1"));
                p.setPista2(rs.getString("pista2"));
                p.setPista3(rs.getString("pista3"));
                lista.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return lista;
    }

    public static void main(String[] args) {
        PalabraDao palabraDAO = new PalabraDao();
        List<Palabra> listaPalabras = palabraDAO.listar();

        if (!listaPalabras.isEmpty()) {
            System.out.println("Palabra a adivinar: " + listaPalabras.get(0).getPalabra());
        } else {
            System.out.println("No hay palabras en el juego.");
        }
    }
}
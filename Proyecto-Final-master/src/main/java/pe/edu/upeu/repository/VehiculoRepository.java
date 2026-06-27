package pe.edu.upeu.repository;

import pe.edu.upeu.model.Vehiculo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class VehiculoRepository {

    public List<Vehiculo> listar() {

        List<Vehiculo> lista = new ArrayList<>();

        String sql =
                "SELECT * FROM vehiculo ORDER BY nombre";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps =
                     conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Vehiculo v = new Vehiculo();

                v.setId(
                        rs.getInt("id")
                );

                v.setNombre(
                        rs.getString("nombre")
                );

                lista.add(v);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return lista;
    }

    public boolean guardar(String nombre) {

        String sql =
                "INSERT INTO vehiculo(nombre) VALUES(?)";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps =
                     conn.prepareStatement(sql)) {

            ps.setString(1, nombre);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public boolean eliminar(int id) {

        String sql =
                "DELETE FROM vehiculo WHERE id=?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps =
                     conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

}
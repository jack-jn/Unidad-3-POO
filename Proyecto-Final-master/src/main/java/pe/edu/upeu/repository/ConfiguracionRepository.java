package pe.edu.upeu.repository;

import pe.edu.upeu.model.Configuracion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConfiguracionRepository {

    public Configuracion obtenerConfiguracion() {

        String sql = "SELECT * FROM configuracion WHERE id = 1";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                Configuracion c = new Configuracion();

                c.setId(rs.getInt("id"));
                c.setNombreEmpresa(rs.getString("nombre_empresa"));
                c.setRuc(rs.getString("ruc"));
                c.setTelefono(rs.getString("telefono"));
                c.setCorreo(rs.getString("correo"));
                c.setDireccion(rs.getString("direccion"));

                c.setTarifa5(rs.getDouble("tarifa_5"));
                c.setTarifa20(rs.getDouble("tarifa_20"));
                c.setTarifa50(rs.getDouble("tarifa_50"));
                c.setTarifaMayor(rs.getDouble("tarifa_mayor"));

                return c;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean actualizarConfiguracion(Configuracion c) {

        String sql = """
                UPDATE configuracion
                SET
                    nombre_empresa=?,
                    ruc=?,
                    telefono=?,
                    correo=?,
                    direccion=?,
                    tarifa_5=?,
                    tarifa_20=?,
                    tarifa_50=?,
                    tarifa_mayor=?
                WHERE id=1
                """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getNombreEmpresa());
            ps.setString(2, c.getRuc());
            ps.setString(3, c.getTelefono());
            ps.setString(4, c.getCorreo());
            ps.setString(5, c.getDireccion());

            ps.setDouble(6, c.getTarifa5());
            ps.setDouble(7, c.getTarifa20());
            ps.setDouble(8, c.getTarifa50());
            ps.setDouble(9, c.getTarifaMayor());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return false;
    }

}
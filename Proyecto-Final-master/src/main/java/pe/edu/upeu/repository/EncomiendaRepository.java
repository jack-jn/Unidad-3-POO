package pe.edu.upeu.repository;

import pe.edu.upeu.enums.EstadoEncomienda;
import pe.edu.upeu.model.Encomienda;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EncomiendaRepository {

    public boolean guardar(Encomienda encomienda) {

        String sql = """
            
                INSERT INTO encomienda
            (
                codigo,
                remitente,
                dni_remitente,
            
                destinatario,
                dni_destinatario,
            
                origen,
                destino,
                descripcion,
            
                peso,
                precio,
            
                estado,
                fecha_envio,
            
                vehiculo,
                placa_vehiculo,
            
                pin_recojo
            )
            VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)
            """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, encomienda.getCodigo());

            ps.setString(2, encomienda.getRemitente());
            ps.setString(3, encomienda.getDniRemitente());

            ps.setString(4, encomienda.getDestinatario());
            ps.setString(5, encomienda.getDniDestinatario());

            ps.setString(6, encomienda.getOrigen());
            ps.setString(7, encomienda.getDestino());
            ps.setString(8, encomienda.getDescripcion());

            ps.setDouble(9, encomienda.getPeso());
            ps.setDouble(10, encomienda.getPrecio());

            ps.setString(11, encomienda.getEstado().name());
            ps.setString(12, encomienda.getFechaEnvio());

            ps.setString(13, encomienda.getVehiculo());
            ps.setString(14, encomienda.getPlacaVehiculo());

            ps.setString(15, encomienda.getPinRecojo());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean actualizar(Encomienda encomienda) {

        String sql = """
            UPDATE encomienda
            SET codigo = ?,
                remitente = ?,
                destinatario = ?,
                origen = ?,
                destino = ?,
                descripcion = ?,
                peso = ?,
                precio = ?,
                estado = ?,
                fecha_envio = ?
            WHERE id = ?
            """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, encomienda.getCodigo());
            ps.setString(2, encomienda.getRemitente());
            ps.setString(3, encomienda.getDestinatario());
            ps.setString(4, encomienda.getOrigen());
            ps.setString(5, encomienda.getDestino());
            ps.setString(6, encomienda.getDescripcion());
            ps.setDouble(7, encomienda.getPeso());
            ps.setDouble(8, encomienda.getPrecio());
            ps.setString(9, encomienda.getEstado().name());
            ps.setString(10, encomienda.getFechaEnvio());
            ps.setInt(11, encomienda.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean actualizarEstado(int id, String estado) {

        String sql =
                "UPDATE encomienda SET estado = ? WHERE id = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps =
                     conn.prepareStatement(sql)) {

            ps.setString(1, estado);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean eliminar(int id) {

        String sql =
                "DELETE FROM encomienda WHERE id = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps =
                     conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public List<Encomienda> listar() {

        List<Encomienda> lista = new ArrayList<>();

        String sql = "SELECT * FROM encomienda";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Encomienda e = new Encomienda();

                e.setId(rs.getInt("id"));
                e.setCodigo(rs.getString("codigo"));
                e.setRemitente(rs.getString("remitente"));
                e.setDniRemitente(
                        rs.getString("dni_remitente")
                );
                e.setDestinatario(rs.getString("destinatario"));
                e.setDniDestinatario(
                        rs.getString("dni_destinatario")
                );
                e.setOrigen(rs.getString("origen"));
                e.setDestino(rs.getString("destino"));
                e.setDescripcion(rs.getString("descripcion"));
                e.setPeso(rs.getDouble("peso"));
                e.setPrecio(rs.getDouble("precio"));

                e.setEstado(
                        EstadoEncomienda.valueOf(
                                rs.getString("estado")
                        )
                );

                e.setFechaEnvio(
                        rs.getString("fecha_envio")
                );
                e.setVehiculo(
                        rs.getString("vehiculo")
                );

                e.setPlacaVehiculo(
                        rs.getString("placa_vehiculo")
                );

                e.setPinRecojo(
                        rs.getString("pin_recojo")
                );

                lista.add(e);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public Encomienda buscarPorCodigo(String codigo) {

        String sql =
                "SELECT * FROM encomienda WHERE codigo = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps =
                     conn.prepareStatement(sql)) {

            ps.setString(1, codigo);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Encomienda e = new Encomienda();

                e.setId(rs.getInt("id"));
                e.setCodigo(rs.getString("codigo"));
                e.setRemitente(rs.getString("remitente"));
                e.setDestinatario(rs.getString("destinatario"));
                e.setOrigen(rs.getString("origen"));
                e.setDestino(rs.getString("destino"));
                e.setDescripcion(rs.getString("descripcion"));
                e.setPeso(rs.getDouble("peso"));
                e.setPrecio(rs.getDouble("precio"));

                e.setEstado(
                        EstadoEncomienda.valueOf(
                                rs.getString("estado")
                        )
                );

                e.setFechaEnvio(
                        rs.getString("fecha_envio")
                );

                return e;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public int contarTotal() {

        String sql =
                "SELECT COUNT(*) FROM encomienda";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps =
                     conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

    public int contarPorEstado(String estado) {

        String sql =
                "SELECT COUNT(*) FROM encomienda WHERE estado = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps =
                     conn.prepareStatement(sql)) {

            ps.setString(1, estado);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }
    public List<Encomienda> historialCliente(String dni) {
        System.out.println("Buscando historial para DNI: " + dni);

        List<Encomienda> lista = new ArrayList<>();

        String sql = """
        SELECT *
        FROM encomienda
        WHERE dni_remitente = ?
           OR dni_destinatario = ?
        ORDER BY id DESC
        """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, dni);
            ps.setString(2, dni);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        "Encontrada encomienda: "
                                + rs.getString("codigo")
                );


                Encomienda e = new Encomienda();

                e.setId(rs.getInt("id"));
                e.setCodigo(rs.getString("codigo"));
                e.setRemitente(rs.getString("remitente"));
                e.setDestinatario(rs.getString("destinatario"));
                e.setDestino(rs.getString("destino"));
                e.setFechaEnvio(rs.getString("fecha_envio"));

                e.setEstado(
                        EstadoEncomienda.valueOf(
                                rs.getString("estado")
                        )
                );

                lista.add(e);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public Encomienda buscarPorCodigoYPin(
            String codigo,
            String pin) {

        String sql = """
        SELECT *
        FROM encomienda
        WHERE codigo = ?
        AND pin_recojo = ?
        """;

        try (Connection conn =
                     ConexionBD.getConnection();

             PreparedStatement ps =
                     conn.prepareStatement(sql)) {

            ps.setString(1, codigo);
            ps.setString(2, pin);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Encomienda e =
                        new Encomienda();

                e.setCodigo(
                        rs.getString("codigo")
                );

                e.setRemitente(
                        rs.getString("remitente")
                );

                e.setDestinatario(
                        rs.getString("destinatario")
                );

                e.setOrigen(
                        rs.getString("origen")
                );

                e.setDestino(
                        rs.getString("destino")
                );

                e.setVehiculo(
                        rs.getString("vehiculo")
                );

                e.setFechaEnvio(
                        rs.getString("fecha_envio")
                );

                e.setEstado(
                        EstadoEncomienda.valueOf(
                                rs.getString("estado")
                        )
                );

                return e;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}
package pe.edu.upeu.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class ConexionBD {

    private static final String URL =
            "jdbc:sqlite:src/main/resources/database/encomiendas.db";

    public static Connection getConnection() {

        Connection conn = null;

        try {
            conn = DriverManager.getConnection(URL);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return conn;
    }

    public static void crearTablas() {

        String sql = """
        CREATE TABLE IF NOT EXISTS encomienda(
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            codigo TEXT UNIQUE,

            remitente TEXT,
            dni_remitente TEXT,

            destinatario TEXT,
            dni_destinatario TEXT,

            origen TEXT,
            destino TEXT,
            descripcion TEXT,

            peso REAL,
            precio REAL,

            estado TEXT,
            fecha_envio TEXT,

            vehiculo TEXT,
            placa_vehiculo TEXT,

            pin_recojo TEXT
        );
        """;

        String sqlCliente = """
        CREATE TABLE IF NOT EXISTS cliente(
            id INTEGER PRIMARY KEY AUTOINCREMENT,

            codigo TEXT UNIQUE,

            nombre_completo TEXT,
            dni TEXT,
            telefono TEXT,

            correo TEXT,
            direccion TEXT,

            fecha_registro TEXT
        );
        """;

        String sqlConfiguracion = """
        CREATE TABLE IF NOT EXISTS configuracion(

            id INTEGER PRIMARY KEY,

            nombre_empresa TEXT,
            ruc TEXT,
            telefono TEXT,
            correo TEXT,
            direccion TEXT,

            tarifa_5 REAL,
            tarifa_20 REAL,
            tarifa_50 REAL,
            tarifa_mayor REAL

        );
        """;

        String sqlVehiculo = """
        CREATE TABLE IF NOT EXISTS vehiculo(

            id INTEGER PRIMARY KEY AUTOINCREMENT,

            nombre TEXT UNIQUE NOT NULL

        );
        """;

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            stmt.execute(sqlCliente);
            stmt.execute(sqlConfiguracion);
            stmt.execute(sqlVehiculo);

            insertarConfiguracionInicial(conn);
            insertarVehiculosIniciales(conn);

            System.out.println("Tablas creadas correctamente");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void insertarConfiguracionInicial(Connection conn) {

        try (Statement stmt = conn.createStatement()) {

            ResultSet rs =
                    stmt.executeQuery(
                            "SELECT COUNT(*) FROM configuracion"
                    );

            if (rs.next() && rs.getInt(1) == 0) {

                stmt.execute("""
                    INSERT INTO configuracion(
                        id,
                        nombre_empresa,
                        ruc,
                        telefono,
                        correo,
                        direccion,
                        tarifa_5,
                        tarifa_20,
                        tarifa_50,
                        tarifa_mayor
                    )
                    VALUES(
                        1,
                        'Sistema de Gestión de Encomiendas',
                        '',
                        '',
                        '',
                        '',
                        10,
                        25,
                        50,
                        80
                    );
                    """);

                System.out.println("Configuración inicial creada.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void insertarVehiculosIniciales(Connection conn) {

        try (Statement stmt = conn.createStatement()) {

            ResultSet rs =
                    stmt.executeQuery(
                            "SELECT COUNT(*) FROM vehiculo"
                    );

            if (rs.next() && rs.getInt(1) == 0) {

                stmt.execute("""
                    INSERT INTO vehiculo(nombre)
                    VALUES
                    ('Camión'),
                    ('Minivan'),
                    ('Moto'),
                    ('Automóvil');
                    """);

                System.out.println("Vehículos iniciales creados.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
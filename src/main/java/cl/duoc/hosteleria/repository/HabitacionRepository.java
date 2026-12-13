package cl.duoc.hosteleria.repository;

import cl.duoc.hosteleria.model.Estandar;
import cl.duoc.hosteleria.model.Habitacion;
import cl.duoc.hosteleria.model.Suite;
import cl.duoc.hosteleria.utils.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;

public class HabitacionRepository {
    private Connection coneLocal;

    public HabitacionRepository() {
    }

    public boolean agregarHabitacion(Habitacion h) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sqlHuesped = "INSERT INTO HUESPED (RUT_HUESPED, NOMBRE_HUESPED, P_APELLIDO_HUESPED, S_APELLIDO_HUESPED, TELEFONO) VALUES(?,?,?,?,?)";
            PreparedStatement psHuesped = coneLocal.prepareStatement(sqlHuesped);
            psHuesped.executeUpdate();

            String sqlHabitacion = """
                               INSERT INTO HABITACION(CODIGO_HABITACION, TIPO_HABITACION, PISO, CANTIDAD_PERSONAS, PRECIO_HABITACION, FECHA_INGRESO, CANT_NOCHES, ESTADO_HABITACION, CANTIDAD_CAMAS, TIPO_CLIMATIZACION, METROS_CUADRADOS, ES_PREMIUM, RUT_HUESPED)
                               VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)
                               """;
            PreparedStatement psHab = coneLocal.prepareStatement(sqlHabitacion);
            psHab.setString(1, h.getCodigo_habitacion());
            psHab.setInt(3, h.getPiso());
            psHab.setInt(4, h.getCantidad_personas());
            psHab.setDouble(5, h.getPrecio_habitacion());
            psHab.setDate(6, java.sql.Date.valueOf(h.getFecha_ingreso()));
            psHab.setInt(7, h.getCant_noches());
            psHab.setString(8, h.getEstado_habitacion());

            if (h instanceof Estandar e) {
                psHab.setString(2, "ESTANDAR");
                psHab.setInt(9, e.getCantidad_camas());
                psHab.setString(10, e.getTipo_Climatizacion());
                psHab.setNull(11, Types.DOUBLE);
                psHab.setNull(12, Types.BOOLEAN);
            } else if (h instanceof Suite s) {
                psHab.setString(2, "SUITE");
                psHab.setNull(9, Types.INTEGER);
                psHab.setNull(10, Types.VARCHAR);
                psHab.setDouble(11, s.getMetros_cuadrados());
                psHab.setBoolean(12, s.isEsPremium());
            }

            psHab.setString(13, h.getHuesped().getRut_huesped());

            int i = psHab.executeUpdate();
            if (i == 1) {
                resp = true;
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            coneLocal.close();
        }
        return resp;
    }

    public boolean modificarHabitacion(Habitacion h) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sqlHuesped = "INSERT INTO HUESPED (RUT_HUESPED, NOMBRE_HUESPED, P_APELLIDO_HUESPED, S_APELLIDO_HUESPED, TELEFONO) VALUES (?,?,?,?,?) ON DUPLICATE KEY UPDATE";
            PreparedStatement psHuesped = coneLocal.prepareStatement(sqlHuesped);
            psHuesped.executeUpdate();

            psHuesped.setString(1, h.getHuesped().getRut_huesped());
            psHuesped.setString(2, h.getHuesped().getNombre_Cliente());
            psHuesped.setString(3, h.getHuesped().getP_apellido_huesped());
            psHuesped.setString(4, h.getHuesped().getS_apellido_huesped());
            psHuesped.setInt(5, h.getHuesped().getTelefono());

            String sqlHabitacion = """
                               UPDATE HABITACION TIPO_HABITACION = ?, PISO = ?, CANTIDAD_PERSONAS = ?, PRECIO_HABITACION = ?, FECHA_INGRESO = ?, CANT_NOCHES = ?, ESTADO_HABITACION = ?, 
                               CANTIDAD_CAMAS = ?, TIPO_CLIMATIZACION = ?, METROS_CUADRADOS = ?, ES_PREMIUM = ?, RUT_HUESPED = ?
                               WHERE CODIGO_HABITACION = ?
                               """;
            PreparedStatement psHab = coneLocal.prepareStatement(sqlHabitacion);
            psHab.setInt(2, h.getPiso());
            psHab.setInt(3, h.getCantidad_personas());
            psHab.setDouble(4, h.getPrecio_habitacion());
            psHab.setDate(5, java.sql.Date.valueOf(h.getFecha_ingreso()));
            psHab.setInt(6, h.getCant_noches());
            psHab.setString(7, h.getEstado_habitacion());

            if (h instanceof Estandar e) {
                psHab.setString(1, "ESTANDAR");
                psHab.setInt(8, e.getCantidad_camas());
                psHab.setString(9, e.getTipo_Climatizacion());
                psHab.setNull(10, Types.DOUBLE);
                psHab.setNull(11, Types.BOOLEAN);
            } else if (h instanceof Suite s) {
                psHab.setString(1, "SUITE");
                psHab.setNull(8, Types.INTEGER);
                psHab.setNull(9, Types.VARCHAR);
                psHab.setDouble(10, s.getMetros_cuadrados());
                psHab.setBoolean(11, s.isEsPremium());
            }
            psHab.setString(12, h.getHuesped().getRut_huesped());

            psHab.setString(13, h.getCodigo_habitacion());

            int i = psHab.executeUpdate();
            if (i == 1) {
                resp = true;
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            coneLocal.close();
        }
        return resp;
    }
}

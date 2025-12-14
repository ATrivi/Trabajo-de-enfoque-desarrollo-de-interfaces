package smartocupation.dao;

import smartocupation.db.ConexionBD;
import smartocupation.modelo.Alquiler;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlquilerDAO {
    public List<Alquiler> buscarPorRango(java.util.Date desde, java.util.Date hasta) {
        List<Alquiler> lista = new ArrayList<>();
        String sql = "SELECT a.id, a.num_expediente, a.fecha_entrada, a.meses_estimados, a.estado_cobro, " +
                "c.nombre AS cliente, v.codigo_ref AS ref, v.precio_alquiler_mensual " +
                "FROM alquileres a " +
                "JOIN clientes c ON a.cliente_id=c.id " +
                "JOIN viviendas v ON a.vivienda_id=v.id " +
                "WHERE a.fecha_entrada BETWEEN ? AND ? ORDER BY a.fecha_entrada DESC";
        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setDate(1, new java.sql.Date(desde.getTime()));
            ps.setDate(2, new java.sql.Date(hasta.getTime()));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Alquiler a = new Alquiler();
                    a.id = rs.getInt("id");
                    a.numExpediente = rs.getString("num_expediente");
                    a.fechaEntrada = rs.getDate("fecha_entrada");
                    a.mesesEstimados = rs.getInt("meses_estimados");
                    a.estadoCobro = rs.getString("estado_cobro");
                    a.clienteNombre = rs.getString("cliente");
                    a.viviendaCodigo = rs.getString("ref");
                    a.precioMensual = rs.getDouble("precio_alquiler_mensual");
                    lista.add(a);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}
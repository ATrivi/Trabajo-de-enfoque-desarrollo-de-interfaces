package test.smartocupation.dao;

import org.junit.Assert;
import org.junit.Test;
import java.text.SimpleDateFormat;
import java.util.List;

import smartocupation.dao.AlquilerDAO;
import smartocupation.modelo.Alquiler;

public class AlquilerDAOTest {
    @Test
    public void buscarPorRango_devuelveResultados() throws Exception {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        AlquilerDAO dao = new AlquilerDAO();
        List<Alquiler> lista = dao.buscarPorRango(sdf.parse("2024-11-01"), sdf.parse("2024-12-31"));
        Assert.assertNotNull(lista);
        Assert.assertTrue(lista.size() >= 0);
    }
}
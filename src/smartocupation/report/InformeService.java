package smartocupation.report;

import smartocupation.modelo.Alquiler;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.List;

public class InformeService {
    public String generarCSV(List<Alquiler> datos, String ruta) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try (FileWriter fw = new FileWriter(ruta)) {
            fw.write("Expediente;FechaEntrada;Meses;EstadoCobro;Cliente;Vivienda;PrecioMensual\n");
            for (Alquiler a : datos) {
                fw.write(a.numExpediente + ";" + sdf.format(a.fechaEntrada) + ";" +
                        a.mesesEstimados + ";" + a.estadoCobro + ";" +
                        a.clienteNombre + ";" + a.viviendaCodigo + ";" + a.precioMensual + "\n");
            }
            return ruta;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
package smartocupation.ui;

import com.toedter.calendar.JDateChooser;
import smartocupation.dao.AlquilerDAO;
import smartocupation.modelo.Alquiler;
import smartocupation.report.InformeService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class VentanaPrincipal extends JFrame {
    private JDateChooser dcDesde;
    private JDateChooser dcHasta;
    private JButton btnBuscar;
    private JButton btnInforme;
    private JTable tabla;
    private DefaultTableModel modelo;

    public VentanaPrincipal() {
        setTitle("SmartOcupation - Consultas de alquileres");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 500);
        setLocationRelativeTo(null);

        JPanel norte = new JPanel(new FlowLayout(FlowLayout.LEFT));
        norte.add(new JLabel("Desde:"));
        dcDesde = new JDateChooser();
        norte.add(dcDesde);
        norte.add(new JLabel("Hasta:"));
        dcHasta = new JDateChooser();
        norte.add(dcHasta);

        btnBuscar = new JButton("Buscar");
        btnInforme = new JButton("Generar informe");
        norte.add(btnBuscar);
        norte.add(btnInforme);
        getContentPane().add(norte, BorderLayout.NORTH);

        modelo = new DefaultTableModel(
                new Object[]{"Expediente", "Fecha", "Meses", "Estado", "Cliente", "Vivienda", "Precio"}, 0);
        tabla = new JTable(modelo);
        getContentPane().add(new JScrollPane(tabla), BorderLayout.CENTER);

        btnBuscar.addActionListener(this::onBuscar);
        btnInforme.addActionListener(this::onInforme);
    }

    private void onBuscar(ActionEvent e) {
        Date d1 = dcDesde.getDate();
        Date d2 = dcHasta.getDate();
        if (d1 == null || d2 == null) {
            JOptionPane.showMessageDialog(this,
                    "Selecciona fecha de inicio y fin.",
                    "Filtro incompleto", JOptionPane.WARNING_MESSAGE);
            return;
        }
        List<Alquiler> datos = new AlquilerDAO().buscarPorRango(d1, d2);
        modelo.setRowCount(0);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for (Alquiler a : datos) {
            modelo.addRow(new Object[]{
                    a.numExpediente, sdf.format(a.fechaEntrada), a.mesesEstimados,
                    a.estadoCobro, a.clienteNombre, a.viviendaCodigo, a.precioMensual
            });
        }
        if (datos.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No hay alquileres en el rango.",
                    "Sin resultados", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void onInforme(ActionEvent e) {
        if (modelo.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this,
                    "Primero haz una búsqueda.", "Informe", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        java.util.List<Alquiler> lista = new java.util.ArrayList<>();
        for (int i = 0; i < modelo.getRowCount(); i++) {
            Alquiler a = new Alquiler();
            a.numExpediente = String.valueOf(modelo.getValueAt(i, 0));
            try {
                a.fechaEntrada = new SimpleDateFormat("yyyy-MM-dd")
                        .parse(String.valueOf(modelo.getValueAt(i, 1)));
            } catch (Exception ex) {
            }
            a.mesesEstimados = Integer.parseInt(String.valueOf(modelo.getValueAt(i, 2)));
            a.estadoCobro = String.valueOf(modelo.getValueAt(i, 3));
            a.clienteNombre = String.valueOf(modelo.getValueAt(i, 4));
            a.viviendaCodigo = String.valueOf(modelo.getValueAt(i, 5));
            a.precioMensual = Double.parseDouble(String.valueOf(modelo.getValueAt(i, 6)));
            lista.add(a);
        }

        JFileChooser fc = new JFileChooser();
        fc.setSelectedFile(new java.io.File("informe_alquileres.csv"));
        if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            String ruta = fc.getSelectedFile().getAbsolutePath();
            String ok = new InformeService().generarCSV(lista, ruta);
            if (ok != null) {
                JOptionPane.showMessageDialog(this,
                        "Informe creado:\n" + ruta, "Informe", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                        "No se pudo crear el informe.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
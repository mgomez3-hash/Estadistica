import javax.swing.*;
import java.awt.event.*;
import javax.swing.DefaultListModel;

public class FrmEstadistica extends JFrame {
    // ================== VARIABLES GLOBALES ==================
    int totalDatos = 0;                   // Cantidad de datos actuales
    double[] datos = new double[100];     // Vector para almacenar los datos

    // ================== COMPONENTES ==================
    private JTextField txtDato;
    private JTextField txtDesviacion;
    private JList<String> lstDatos;
    private JButton btnAgregar, btnQuitar, btnDesviacion;

    // ================== CONSTRUCTOR ==================
    public FrmEstadistica() {
        setTitle("Estadísticas");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Etiqueta
        JLabel label1 = new JLabel("Dato:");
        label1.setBounds(20, 20, 50, 25);
        add(label1);

        // Caja de texto para dato
        txtDato = new JTextField();
        txtDato.setBounds(80, 20, 100, 25);
        add(txtDato);

        // Lista para mostrar los datos
        lstDatos = new JList<>();
        JScrollPane scroll = new JScrollPane(lstDatos);
        scroll.setBounds(200, 20, 150, 150);
        add(scroll);

        // Botón Agregar
        btnAgregar = new JButton("Agregar");
        btnAgregar.setBounds(20, 60, 100, 25);
        add(btnAgregar);

        // Botón Quitar
        btnQuitar = new JButton("Quitar");
        btnQuitar.setBounds(20, 100, 100, 25);
        add(btnQuitar);

        // Botón Desviación
        btnDesviacion = new JButton("Desviación");
        btnDesviacion.setBounds(50, 200, 120, 25);
        add(btnDesviacion);

        // Caja de texto Desviación
        txtDesviacion = new JTextField();
        txtDesviacion.setBounds(180, 200, 100, 25);
        txtDesviacion.setEnabled(false);
        add(txtDesviacion);

        // ================== EVENTOS ==================
        btnAgregar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                btnAgregarActionPerformed();
            }
        });

        btnQuitar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                btnQuitarActionPerformed();
            }
        });

        btnDesviacion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                btnDesviacionActionPerformed();
            }
        });
    }

    // ================== MÉTODOS AUXILIARES ==================
    private void mostrar() {
        DefaultListModel<String> dlm = new DefaultListModel<>();
        for (int i = 0; i < totalDatos; i++) {
            dlm.addElement(String.valueOf(datos[i]));
        }
        lstDatos.setModel(dlm);
    }

    private void btnAgregarActionPerformed() {
        try {
            if (totalDatos < datos.length) {
                double dato = Double.parseDouble(txtDato.getText());
                totalDatos++;
                datos[totalDatos - 1] = dato;
                mostrar();
            } else {
                JOptionPane.showMessageDialog(this, "No se pueden agregar más datos");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error en el dato digitado:\n" + ex);
        }
    }

    private void btnQuitarActionPerformed() {
        if (totalDatos > 0 && lstDatos.getSelectedIndex() >= 0) {
            for (int i = lstDatos.getSelectedIndex(); i < totalDatos - 1; i++) {
                datos[i] = datos[i + 1];
            }
            totalDatos--;
            mostrar();
        } else {
            JOptionPane.showMessageDialog(this, "No hay dato seleccionado");
        }
    }

    private void btnDesviacionActionPerformed() {
        txtDesviacion.setText(String.format("%4f",Desviacion()));
    }

    // ================== FUNCIONES ESTADÍSTICAS ==================
    private double Sumatoria() {
        double s = 0;
        for (int i = 0; i < totalDatos; i++) {
            s = s + datos[i];
        }
        return s;
    }

    private double Promedio() {
        double p = 0;
        if (totalDatos > 0) {
            p = Sumatoria() / totalDatos;
        }
        return p;
    }

    private double Desviacion() {
        double d = 0;
        if (totalDatos > 1) {
            double p = Promedio();
            double s = 0;
            for (int i = 0; i < totalDatos; i++) {
                s = s + Math.abs(datos[i] - p);
            }
            d = s / (totalDatos - 1);
        }
        return d;
    }
}
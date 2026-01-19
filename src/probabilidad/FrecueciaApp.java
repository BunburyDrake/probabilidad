package probabilidad;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;


public class FrecueciaApp extends JFrame {

    /**
	 * 
	 */
	private static final long serialVersionUID = 6280661133634804623L;
	private JTextField textField;
    private JLabel label;
    private JButton buttonFrecuencias, buttonTendencia, buttonDispersion, buttonForma, buttonRegresion;
    private JTable table;
    private JScrollPane scrollPane;
    private int tamañoConjunto;
    private double[] datos;

    public FrecueciaApp() {
    	getContentPane().setBackground(new Color(128, 255, 255));
        setTitle("Tabla de Frecuencias y Estadística");
        setSize(630, 499);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);

        label = new JLabel("Ingrese el tamaño del conjunto de datos:");
        textField = new JTextField(10);
        buttonFrecuencias = new JButton("Generar Tabla");
        buttonFrecuencias.setBackground(new Color(193, 255, 214));
        buttonTendencia = new JButton("Medidas de Tendencia");
        buttonTendencia.setBackground(new Color(193, 255, 214));
        buttonDispersion = new JButton("Medidas de Dispersión");
        buttonDispersion.setBackground(new Color(193, 255, 214));
        buttonForma = new JButton("Medidas de Forma");
        buttonForma.setBackground(new Color(193, 255, 214));
        buttonRegresion = new JButton("Regresión Lineal");
        buttonRegresion.setBackground(new Color(193, 255, 214));

        getContentPane().setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel();
        inputPanel.setBackground(new Color(128, 255, 255));
        inputPanel.add(label);
        inputPanel.add(textField);
        inputPanel.add(buttonFrecuencias);
        inputPanel.add(buttonTendencia);
        inputPanel.add(buttonDispersion);
        inputPanel.add(buttonForma);
        inputPanel.add(buttonRegresion);

        getContentPane().add(inputPanel, BorderLayout.NORTH);

        buttonFrecuencias.addActionListener(e -> {
            try {
                tamañoConjunto = Integer.parseInt(textField.getText());
                if (tamañoConjunto <= 0) {
                    JOptionPane.showMessageDialog(null, "El tamaño debe ser mayor que 0.");
                    return;
                }

                datos = new double[tamañoConjunto];
                for (int i = 0; i < tamañoConjunto; i++) {
                    String input = JOptionPane.showInputDialog("Ingrese el dato " + (i + 1) + ":");
                    datos[i] = Double.parseDouble(input);
                }

                Arrays.sort(datos);
                generarTablaFrecuencias();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Por favor, ingrese un número válido.");
            }
        });

        buttonTendencia.addActionListener(e -> {
            if (datos == null || datos.length == 0) {
                JOptionPane.showMessageDialog(null, "Primero genere la tabla de frecuencias.");
                return;
            }
            new MedidasTendenciaApp(datos).setVisible(true);
        });

        buttonDispersion.addActionListener(e -> {
            if (datos == null || datos.length == 0) {
                JOptionPane.showMessageDialog(null, "Primero genere la tabla de frecuencias.");
                return;
            }
            new MedidasDispercionApp(datos).setVisible(true);
        });

        buttonForma.addActionListener(e -> {
            if (datos == null || datos.length == 0) {
                JOptionPane.showMessageDialog(null, "Primero genere la tabla de frecuencias.");
                return;
            }
            new MedidasDeFormaApp(datos).setVisible(true);
        });

        buttonRegresion.addActionListener(e -> {
            new RegresionLineaApp().setVisible(true);
        });
    }

    private void generarTablaFrecuencias() {
        String[] columnNames = {
            "Dato", "Frecuencia Absoluta", "Frecuencia Relativa",
            "Frecuencia Acumulada", "Frecuencia Relativa Acumulada"
        };
        List<Object[]> rows = new ArrayList<>();

        double frecuenciaAcumulada = 0;
        double frecuenciaRelativaAcumulada = 0;

        for (int i = 0; i < datos.length; i++) {
            double dato = datos[i];
            int frecuenciaAbsoluta = 1;

            while (i + 1 < datos.length && datos[i + 1] == dato) {
                frecuenciaAbsoluta++;
                i++;
            }

            double frecuenciaRelativa = (double) frecuenciaAbsoluta / datos.length;
            frecuenciaAcumulada += frecuenciaAbsoluta;
            frecuenciaRelativaAcumulada += frecuenciaRelativa;

            rows.add(new Object[]{
                dato,
                frecuenciaAbsoluta,
                String.format("%.2f", frecuenciaRelativa),
                frecuenciaAcumulada,
                String.format("%.2f", frecuenciaRelativaAcumulada)
            });
        }

        Object[][] data = new Object[rows.size()][5];
        for (int i = 0; i < rows.size(); i++) {
            data[i] = rows.get(i);
        }

        table = new JTable(data, columnNames);
        table.setGridColor(new Color(254, 218, 244));
        table.setOpaque(false);
        table.setBackground(new Color(193, 255, 214));
        scrollPane = new JScrollPane(table);
        scrollPane.setOpaque(false);
        scrollPane.setBackground(new Color(128, 255, 255));
        getContentPane().add(scrollPane, BorderLayout.CENTER);

        revalidate();
        repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrecueciaApp().setVisible(true));
    }
}

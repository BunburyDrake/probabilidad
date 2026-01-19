package probabilidad;

import javax.swing.*;
import java.awt.*;

public class Permutacion extends JFrame {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTextField[] campos = new JTextField[5];
    private JTextArea resultado;

    public Permutacion() {
        setTitle("Cantidad de Permutaciones");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setLayout(new BorderLayout());

        JPanel panelEntrada = new JPanel(new GridLayout(6, 2));
        panelEntrada.setBackground(new Color(128, 255, 128));
        for (int i = 0; i < 5; i++) {
            panelEntrada.add(new JLabel("Dato " + (i + 1) + ":"));
            campos[i] = new JTextField();
            panelEntrada.add(campos[i]);
        }

        JButton calcularBtn = new JButton("Calcular cantidad de permutaciones");
        calcularBtn.setBackground(new Color(255, 128, 192));
        panelEntrada.add(calcularBtn);

        getContentPane().add(panelEntrada, BorderLayout.NORTH);

        resultado = new JTextArea();
        resultado.setBackground(new Color(128, 255, 255));
        resultado.setEditable(false);
        getContentPane().add(new JScrollPane(resultado), BorderLayout.CENTER);

        calcularBtn.addActionListener(e -> calcularCantidad());
    }

    private void calcularCantidad() {
        try {
            String[] datos = new String[5];
            for (int i = 0; i < 5; i++) {
                datos[i] = campos[i].getText().trim();
                if (datos[i].isEmpty()) {
                    throw new IllegalArgumentException("Todos los campos deben estar completos.");
                }
            }

            int n = 5;
            StringBuilder res = new StringBuilder("Cantidad de permutaciones posibles:\n");

            for (int r = 1; r <= n; r++) {
                long permutaciones = factorial(n) / factorial(n - r);
                res.append("P(").append(n).append(", ").append(r).append(") = ")
                   .append(permutaciones).append("\n");
            }

            resultado.setText(res.toString());

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private long factorial(int num) {
        long f = 1;
        for (int i = 2; i <= num; i++) {
            f *= i;
        }
        return f;
    }
}

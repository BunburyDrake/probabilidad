package probabilidad;
import javax.swing.*;
import java.awt.*;

public class Combinacion extends JFrame {
    /**
	 * 
	 */
	private static final long serialVersionUID = 8253400770105762666L;
	private JTextField[] campos = new JTextField[5];
    private JTextArea resultado;

    public Combinacion() {
    	setBackground(new Color(128, 255, 255));
        setTitle("Cantidad de Combinaciones");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setLayout(new BorderLayout());

        JPanel panelEntrada = new JPanel(new GridLayout(6, 2));
        for (int i = 0; i < 5; i++) {
            panelEntrada.add(new JLabel("Dato " + (i + 1) + ":"));
            campos[i] = new JTextField();
            panelEntrada.add(campos[i]);
        }

        JButton calcularBtn = new JButton("Calcular cantidad de combinaciones");
        calcularBtn.setBackground(new Color(128, 255, 128));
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
            StringBuilder res = new StringBuilder("Cantidad de combinaciones posibles:\n");

            for (int r = 1; r <= n; r++) {
                long combinaciones = factorial(n) / (factorial(r) * factorial(n - r));
                res.append("C(").append(n).append(", ").append(r).append(") = ")
                   .append(combinaciones).append("\n");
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

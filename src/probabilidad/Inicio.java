package probabilidad;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class Inicio {

	public JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Inicio window = new Inicio();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Inicio() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	public void initialize() {
		frame = new JFrame();
		frame.getContentPane().setBackground(new Color(128, 255, 128));
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		frame.setLocationRelativeTo(null);
		
		JButton btnEstadistica = new JButton("Estadistica");
		btnEstadistica.setBackground(new Color(0, 255, 255));
		btnEstadistica.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				FrecueciaApp lol=new FrecueciaApp();
				lol.setVisible(true);
			}
		});
		btnEstadistica.setBounds(146, 50, 125, 23);
		frame.getContentPane().add(btnEstadistica);
		
		JButton btnCombinacion = new JButton("Conbinacion");
		btnCombinacion.setBackground(new Color(0, 255, 255));
		btnCombinacion.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Combinacion c=new Combinacion();
				c.setVisible(true);
			}
		});
		btnCombinacion.setBounds(146, 96, 125, 23);
		frame.getContentPane().add(btnCombinacion);
		
		JButton btnPermutacion = new JButton("Permutacion");
		btnPermutacion.setBackground(new Color(0, 255, 255));
		btnPermutacion.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Permutacion pkf=new Permutacion();
				pkf.setVisible(true);
			}
		});
		btnPermutacion.setBounds(146, 147, 125, 23);
		frame.getContentPane().add(btnPermutacion);
		
		JButton btnConjuntos = new JButton("Conjuntos");
		btnConjuntos.setBackground(new Color(0, 255, 255));
		btnConjuntos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				OperacionConjuntosApp po=new OperacionConjuntosApp();
				po.setVisible(true);
			}
		});
		btnConjuntos.setBounds(146, 195, 125, 23);
		frame.getContentPane().add(btnConjuntos);
		
	}
	public static void main1(String[] args) {
        SwingUtilities.invokeLater(() -> new Inicio().setVisible(true));
    }

	Object setVisible(boolean b) {
		// TODO Auto-generated method stub
		return null;
	}
}

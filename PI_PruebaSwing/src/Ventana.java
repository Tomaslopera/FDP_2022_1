import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JCheckBox;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent; //Hay que importarlo, el diseñador no lo hace

public class Ventana {

	private JFrame frame;
	private JButton btnPruebas;
	private JTextField TextField;
	private JLabel resultado;
	
	public JFrame getFrame() {
		return frame;
	}

	public void setFrame(JFrame frame) {
		this.frame = frame;
	}

	public Ventana() { // CONSTRUCTOR
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				System.out.println("El mouse ha entrado");
			}
			@Override
			public void mouseExited(MouseEvent e) {
				System.out.println("El mouse ha salido");
			}
		});
		frame.setBounds(100, 100, 600, 465);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		btnPruebas = new JButton("Prueba");
		btnPruebas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				resultado.setText(TextField.getText());
			}
		});
		btnPruebas.setBounds(240, 200, 117, 29);
		frame.getContentPane().add(btnPruebas);
		
		TextField = new JTextField();
		TextField.setFont(new Font("Times New Roman", Font.PLAIN, 13));
		TextField.setBounds(240, 162, 117, 26);
		frame.getContentPane().add(TextField);
		TextField.setColumns(10);
		
		JLabel Label = new JLabel("Nombre:");
		Label.setBounds(249, 143, 61, 16);
		frame.getContentPane().add(Label);
		
		resultado = new JLabel("");
		resultado.setBounds(150, 276, 109, 39);
		frame.getContentPane().add(resultado);
		
		JComboBox comboBox = new JComboBox();
		comboBox.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println(comboBox.getSelectedItem());
			}
		});
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"10", "20", "30"}));
		comboBox.setBounds(384, 135, 150, 80);
		frame.getContentPane().add(comboBox);
		
		JCheckBox CheckBox = new JCheckBox("New check box");
		CheckBox.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (CheckBox.isSelected()) {
					System.out.println("Seleccionado");
				} else {
					System.out.println("No seleccionado");
				}
			}
		});
		CheckBox.setBounds(384, 190, 150, 46);
		frame.getContentPane().add(CheckBox);
		
		JRadioButton rbA = new JRadioButton("A");
		rbA.setBounds(53, 201, 141, 23);
		frame.getContentPane().add(rbA);
		
		JRadioButton rbB = new JRadioButton("B");
		rbB.setBounds(53, 236, 141, 23);
		frame.getContentPane().add(rbB);
		
		JRadioButton[] arreglo = new JRadioButton[2];
		arreglo[0] = rbA;
		arreglo[1] = rbB;
		
		ButtonGroup grupo = new ButtonGroup();
		for  (int i = 0; i < arreglo.length; i++) {
			grupo.add(arreglo[i]);
		}
		
	}
}

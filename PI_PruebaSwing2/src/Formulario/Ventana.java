package Formulario;

import java.awt.Color;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JRadioButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ButtonGroup;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Ventana {

	private JFrame frame;
	private JLabel lblUsuario;
	private JLabel lblContrasena;
	private JLabel lblValidar;
	private JLabel lblCarrera;
	private JLabel lblBecado;
	private JLabel lblAceptarTerminos;
	private JPasswordField pwValidar;
	private JPasswordField pwContraseña;
	private JTextField tfNombreUsuario;
	private JComboBox comboCarrera;
	private JRadioButton rbSi;
	private JRadioButton rbNo;
	private JCheckBox cbTerminos;
	private JButton ButtonRegistrar;
	private boolean boolPrincipal;
	private boolean boolValidacion;

//	public static void main(String[] args) {
//		EventQueue.invokeLater(new Runnable() {
//			public void run() {
//				try {
//					Ventana window = new Ventana();
//					window.frame.setVisible(true);
//				} catch (Exception e) {
//					e.printStackTrace();
//				}
//			}
//		});
//	}
	
	public Ventana() {
		initialize();
	}

	public JFrame getFrame() {
		return frame;
	}

	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 573, 400);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblUsuario = new JLabel("Nombre Usuario: ");
		lblUsuario.setBounds(20, 20, 131, 24);
		lblUsuario.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		frame.getContentPane().add(lblUsuario);
		
		lblContrasena = new JLabel("Contraseña:");
		lblContrasena.setBounds(20, 56, 131, 24);
		lblContrasena.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		frame.getContentPane().add(lblContrasena);
		
		lblValidar = new JLabel("Validar:");
		lblValidar.setBounds(20, 95, 131, 24);
		lblValidar.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		frame.getContentPane().add(lblValidar);
		
		lblCarrera = new JLabel("Carrera:");
		lblCarrera.setBounds(20, 143, 131, 24);
		lblCarrera.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		frame.getContentPane().add(lblCarrera);
		
		lblBecado = new JLabel("Becado:");
		lblBecado.setBounds(20, 179, 64, 24);
		lblBecado.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		frame.getContentPane().add(lblBecado);
		
		lblAceptarTerminos = new JLabel("Aceptar Terminos");
		lblAceptarTerminos.setBounds(20, 215, 131, 24);
		lblAceptarTerminos.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		frame.getContentPane().add(lblAceptarTerminos);
		
		tfNombreUsuario = new JTextField();
		tfNombreUsuario.setBounds(143, 19, 130, 26);
		tfNombreUsuario.setFont(new Font("Lucida Grande", Font.PLAIN, 16));
		frame.getContentPane().add(tfNombreUsuario);
		tfNombreUsuario.setColumns(10);
		
		// Grupo para elegir un solo botón
		
		rbSi = new JRadioButton("Si");
		rbSi.setBounds(143, 179, 52, 23);
		frame.getContentPane().add(rbSi);
		
		rbNo = new JRadioButton("No");
		rbNo.setBounds(221, 179, 52, 23);
		frame.getContentPane().add(rbNo);
		
		ButtonGroup grupoBecado = new ButtonGroup();
		grupoBecado.add(rbSi);
		grupoBecado.add(rbNo);
		
		//
		
		cbTerminos = new JCheckBox("");
		cbTerminos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String usuario = tfNombreUsuario.getText();
				String carrera = (String) comboCarrera.getSelectedItem();
				boolean becado = rbSi.isSelected() || rbNo.isSelected();
				if (cbTerminos.isSelected() 
						&& boolValidacion 
						&& !usuario.equals("") 
						&& !carrera.equals("-")
						&& becado) { // Comando para que el botón quede habilitado, ! -> Diferente
					ButtonRegistrar.setEnabled(true);
				} else {
					ButtonRegistrar.setEnabled(false);
				}
			}
		});
		cbTerminos.setBounds(143, 215, 28, 23);
		frame.getContentPane().add(cbTerminos);
		
		comboCarrera = new JComboBox();
		comboCarrera.setBounds(143, 143, 131, 27);
		comboCarrera.setModel(new DefaultComboBoxModel(new String[] {"-", "Sistemas", "Fisica", "Biomedica", "Administrativa"}));
		comboCarrera.setFont(new Font("Lucida Grande", Font.PLAIN, 14));
		frame.getContentPane().add(comboCarrera);
		
		pwContraseña = new JPasswordField();
		pwContraseña.setBounds(143, 55, 130, 26);
		pwContraseña.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				String contraseña = new String(pwContraseña.getPassword());
				if (contraseña.length()>=8) { //Definir que una contraseña sea mayor para permitirla
					pwContraseña.setBackground(Color.GREEN);
					boolPrincipal = true;
				} else {
					pwContraseña.setBackground(Color.RED);
					boolPrincipal = false;
				}
			}
		});
		frame.getContentPane().add(pwContraseña);
		
		pwValidar = new JPasswordField();
		pwValidar.setBounds(143, 94, 130, 26);
		pwValidar.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				String contraseña = new String(pwContraseña.getPassword());
				String validar = new String(pwValidar.getPassword());
				if (contraseña.equals(validar) && boolPrincipal) {
					pwValidar.setBackground(Color.GREEN);
					boolValidacion = true;
				} else {
					pwValidar.setBackground(Color.RED);
					boolValidacion = false;
				}
			}
		});
		frame.getContentPane().add(pwValidar);
		
		ButtonRegistrar = new JButton("Registrar");
		ButtonRegistrar.setBounds(111, 272, 117, 29);
		ButtonRegistrar.setEnabled(false);
		frame.getContentPane().add(ButtonRegistrar);
	}

	public JLabel getLblUsuario() {
		return lblUsuario;
	}

	public void setLblUsuario(JLabel lblUsuario) {
		this.lblUsuario = lblUsuario;
	}
}

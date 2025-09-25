import java.awt.EventQueue;

public class Principal {
	
	public static void main(String[] args) {
		Ventana window = new Ventana();
		window.getFrame().setVisible(true);
//		EventQueue.invokeLater(new Runnable() { ES LO MISMO
//			public void run() {
//				try {
//					Ventana window = new Ventana();
//					window.getFrame().setVisible(true);
//				} catch (Exception e) {
//					e.printStackTrace();
//				}
//			}
//		});
	}

}

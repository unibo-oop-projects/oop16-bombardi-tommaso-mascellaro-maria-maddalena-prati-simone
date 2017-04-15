package view.panels;

import javax.swing.JButton;
import javax.swing.JPanel;

import view.panels.interfaces.PanelUserOne;

public class PanelUserOneImpl extends JPanel implements PanelUserOne {

	private static final long serialVersionUID = 1L;
	
	private final JButton btnRent;
	private final JButton btnBuy;
	private final JButton btnSkipass;
	private final JButton btnInstructor;
	private final JButton btnStorage;
	
	private final JButton btnTornaMenu;
	
	public PanelUserOneImpl(){
		
		
		this.btnRent = new JButton ("NOLEGGIO");
		this.btnRent.setBounds(10, 10, 150, 50);
		this.add(btnRent);
		
		this.btnBuy = new JButton ("ACQUISTI");
		this.btnBuy.setBounds(200, 10, 150, 50);
		this.add(btnBuy);
		
		this.btnSkipass = new JButton ("SKIPASS");
		this.btnSkipass.setBounds(10, 80, 150, 50);
		this.add(btnSkipass);
		
		this.btnStorage = new JButton ("DEPOSITO");
		this.btnStorage.setBounds(200, 80, 150, 50);
		this.add(btnStorage);
		
		this.btnInstructor = new JButton ("MAESTRO");
		this.btnInstructor.setBounds(10, 150, 150, 50);
		this.add(btnInstructor);
		
		this.btnTornaMenu = new JButton ("Torna al Menù");
		this.btnTornaMenu.setBounds(300, 400, 150, 50);
		this.add(btnTornaMenu);
		
		this.setLayout(null);
		this.setVisible(false);
		
	}

	@Override
	public JPanel getPanelUserOne() {
		return this;
	}

	@Override
	public JButton getBtnTornaMenu() {
		return this.btnTornaMenu;
	}

	@Override
	public JButton getBtnSkipass() {
		return this.btnSkipass;
	}

	@Override
	public JButton getBtnBuy() {
		return this.btnBuy;
	}

	@Override
	public JButton getBtnRent() {
		return this.btnRent;
	}

	@Override
	public JButton getBtnStorage() {
		return this.btnStorage;
	}

	@Override
	public JButton getBtnInstructor() {
		return this.btnInstructor;
	}
}

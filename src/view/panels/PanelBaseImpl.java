package view.panels;

import java.awt.CardLayout;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import view.panels.interfaces.PanelBase;


public class PanelBaseImpl extends JPanel implements PanelBase{
	
	private static final long serialVersionUID = 1L;
	
	private final CardLayout cl = new CardLayout();
	private final JPanel panelWelcome;
	
	private final JButton btnUser;
	private final JButton btnAdmin;
	private final JLabel benvenuto;

	
	public PanelBaseImpl (){
		//PANNELLO BASE
		this.setLayout(cl);
		
		//PANNELLO DI INIZIO
		this.panelWelcome = new JPanel();
		
		this.benvenuto = new JLabel ("BENVENUTO");
		this.benvenuto.setBounds(100, 20, 300, 100);
		this.benvenuto.setFont(new Font("Tahoma", Font.PLAIN, 50));
		this.panelWelcome.add(benvenuto);
		this.btnUser = new JButton ("Accedi come Utente");
		this.btnUser.setBounds(20, 160, 150, 50);
		this.btnAdmin = new JButton ("Accedi come Amministratore");
		this.btnAdmin.setBounds(300, 400, 150, 50);
		this.panelWelcome.add(btnUser);
		this.panelWelcome.add(btnAdmin);
		this.panelWelcome.setLayout(null);
		this.panelWelcome.setVisible(false);
		this.panelWelcome.setOpaque(true);
		this.setOpaque(true);
		this.setVisible(true);
		
	}

	@Override
	public JPanel getPanelBase() {
		return this;
	}

	@Override
	public JButton getBtnUserPanel() {
		return this.btnUser;
	}

	@Override
	public JButton getBtnAdminPanel() {
		return this.btnAdmin;
	}

	@Override
	public JPanel getPanelWelcome() {
		return this.panelWelcome;
	}

}

package view.panels;

import java.awt.CardLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import view.panels.interfaces.PanelBase;


public class PanelBaseImpl implements PanelBase{
	
	private final CardLayout cl = new CardLayout();
	private final JPanel panelBase;
	private final JPanel panelWelcome;
	
	private final JButton btnUser;
	private final JButton btnAdmin;
	private final JLabel benvenuto;
	
	private final JPanel panelUser;
	private final JPanel panelAdmin;
	
	private final JButton btnBuy;
	private final JButton btnRent;
	
	private final JButton btnGain;
	
	
	public PanelBaseImpl (){
		
		//PANNELLO BASE
		this.panelBase = new JPanel();
		this.panelBase.setLayout(cl);
		
		//PANNELLO DI INIZIO
		this.panelWelcome = new JPanel();
		this.benvenuto = new JLabel ("BENVENUTO");
		this.panelWelcome.add(benvenuto);
		this.btnUser = new JButton ("Accedi come Utente");
		this.btnAdmin = new JButton ("Accedi come Amministratore");
		this.panelWelcome.add(btnUser);
		this.panelWelcome.add(btnAdmin);
		
		//PANNELLO UTENTE
		this.panelUser = new JPanel ();
		this.btnBuy = new JButton ("ACQUISTO");
		this.btnRent = new JButton ("NOLEGGIO");
		this.panelUser.add(btnBuy);
		this.panelUser.add(btnRent);
		
		//PANNELLO AMMINISTRATORE
		this.panelAdmin = new JPanel ();
		this.btnGain = new JButton ("GUADAGNO");
		this.panelAdmin.add(btnGain);
		
	}


	@Override
	public JPanel getPanelBase() {
		// TODO Auto-generated method stub
		return this.panelBase;
	}


	@Override
	public JPanel getPanelUser() {
		// TODO Auto-generated method stub
		return this.panelUser;
	}


	@Override
	public JPanel getPanelAdmin() {
		// TODO Auto-generated method stub
		return this.panelAdmin;
	}


	@Override
	public JButton getUserPanel() {
		// TODO Auto-generated method stub
		return this.btnUser;
	}


	@Override
	public JButton getAdminPanel() {
		// TODO Auto-generated method stub
		return this.btnAdmin;
	}


	@Override
	public JPanel getPanelWelcome() {
		// TODO Auto-generated method stub
		return this.panelWelcome;
	}

}

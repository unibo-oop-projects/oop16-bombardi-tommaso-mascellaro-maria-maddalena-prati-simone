package view.panels;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;


import view.panels.interfaces.PanelLoginAdmin;

public class PanelLoginAdminImpl extends JPanel implements PanelLoginAdmin {
	
	private static final long serialVersionUID = 1L;

	//private final JPanel panelLoginAdmin;
	private final JLabel labLoginAdmin;
	private final JLabel labusername;
	private final JLabel labpassword;
	
	private final JTextField password;
	private final JTextField username;
	
	private final JButton login;
	private final JButton btnReturnMenu;
	
	public PanelLoginAdminImpl(){
		
		this.labLoginAdmin = new JLabel("LOGIN ADMIN");
	    this.labLoginAdmin.setBounds(90, 15, 100, 16);
		this.add(labLoginAdmin);
		
		this.labusername = new JLabel("Username");
		this.labusername.setBounds(20, 53, 100, 16);
		this.add(labusername);
		
		this.labpassword = new JLabel("Password");
		this.labpassword.setBounds(20, 93, 100, 16);
		this.add(labpassword);
		
		this.username = new JTextField();
		this.username.setBounds(107, 47, 130, 26);
		this.add(username);
		this.username.setColumns(10);
		
		this.password = new JPasswordField();
		this.password.setBounds(107, 87, 130, 26);
		this.add(password);
		this.password.setColumns(10);
		
		
		this.login = new JButton("login");
		this.login.setBounds(50, 200, 130, 26);
		this.add(login);
		
		this.btnReturnMenu = new JButton("torna al menù");
		this.btnReturnMenu.setBounds(200, 200, 130, 26);
		this.add(btnReturnMenu);
		this.setLayout(null);
		this.setVisible(false);
		
	}

	@Override
	public JPanel getLoginAdminPanel() {
		return this;
	}

	@Override
	public JTextField getUsername() {
		return this.username;
	}

	@Override
	public JTextField getPassword() {
		return this.password;
	}

	@Override
	public JButton getBtnLogin() {
		return this.login;
	}

	@Override
	public JButton getBtnReturnMenu() {
		return this.btnReturnMenu;
	}

}

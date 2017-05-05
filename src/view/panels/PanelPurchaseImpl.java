package view.panels;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import view.panels.interfaces.PanelPurchase;

public class PanelPurchaseImpl extends JPanel implements PanelPurchase {

	private static final long serialVersionUID = 1L;
	
	private final JLabel labUser;
	private final JLabel labPass;
	private final JLabel labTitle1;
	private final JLabel labTitle2;
	private final JTextField username;
	private final JTextField password;
	private final JLabel labName;
	private final JLabel labSurname;
	private final JTextField name;
	private final JTextField surname;
	
	private final JLabel labUser2;
	private final JLabel labPass2;
	private final JTextField username2;
	private final JTextField password2;

	private final JButton btnLogin;
	private final JButton btnReg;

	private final JButton btnRetMenu;
	private final Color bluette;

	
	public PanelPurchaseImpl(){
		
		this.labTitle1 = new JLabel("Sei già registrato? Accedi");
		this.labTitle1.setBounds((int)(FrameSize.WIDTH.getValue()/15), (int)(FrameSize.HEIGHT.getValue()/20), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/10);
		this.labTitle1.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/35));
		this.labTitle1.setForeground(Color.RED);
		this.add(labTitle1);
		
		this.labTitle2 = new JLabel("Registrati come nuovo utente");
		this.labTitle2.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/20), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/10);
		this.labTitle2.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/35));
		this.labTitle2.setForeground(Color.RED);
		this.add(labTitle2);
		
		this.labUser = new JLabel("Username");
		this.labUser.setBounds((int)(FrameSize.WIDTH.getValue()/15), (int)(FrameSize.HEIGHT.getValue()/7), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/20);
		this.labUser.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/35));
		this.add(labUser);
		
		this.username = new JTextField();
		this.username.setBounds((int)(FrameSize.WIDTH.getValue()/4), (int)(FrameSize.HEIGHT.getValue()/7), FrameSize.WIDTH.getValue()/5, FrameSize.HEIGHT.getValue()/20);
		this.add(username);
		
		this.labUser2 = new JLabel("Username");
		this.labUser2.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/7), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/20);
		this.labUser2.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/35));
		this.add(labUser2);
		
		this.username2 = new JTextField();
		this.username2.setBounds((int)(FrameSize.WIDTH.getValue()/1.5), (int)(FrameSize.HEIGHT.getValue()/7), FrameSize.WIDTH.getValue()/5, FrameSize.HEIGHT.getValue()/20);
		this.add(username2);
		
		this.labPass = new JLabel("Password");
		this.labPass.setBounds((int)(FrameSize.WIDTH.getValue()/15), (int)(FrameSize.HEIGHT.getValue()/5), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/20);
		this.labPass.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/35));
		this.add(labPass);
		
		this.password = new JPasswordField();
		this.password.setBounds((int)(FrameSize.WIDTH.getValue()/4), (int)(FrameSize.HEIGHT.getValue()/5), FrameSize.WIDTH.getValue()/5, FrameSize.HEIGHT.getValue()/20);
		this.add(password);
		
		this.labPass2 = new JLabel("Password");
		this.labPass2.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/5), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/20);
		this.labPass2.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/35));
		this.add(labPass2);

		this.password2 = new JPasswordField();
		this.password2.setBounds((int)(FrameSize.WIDTH.getValue()/1.5), (int)(FrameSize.HEIGHT.getValue()/5), FrameSize.WIDTH.getValue()/5, FrameSize.HEIGHT.getValue()/20);
		this.add(password2);
		
		this.labName = new JLabel("Nome");
		this.labName.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/3.9), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/20);
		this.labName.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/35));
		this.add(labName);
		
		this.name = new JTextField();
		this.name.setBounds((int)(FrameSize.WIDTH.getValue()/1.5), (int)(FrameSize.HEIGHT.getValue()/3.9), FrameSize.WIDTH.getValue()/5, FrameSize.HEIGHT.getValue()/20);
		this.add(name);
		
		this.labSurname = new JLabel("Cognome");
		this.labSurname.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/3.2), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/20);
		this.labSurname.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/35));
		this.add(labSurname);
		
		this.surname = new JPasswordField();
		this.surname.setBounds((int)(FrameSize.WIDTH.getValue()/1.5), (int)(FrameSize.HEIGHT.getValue()/3.2), FrameSize.WIDTH.getValue()/5, FrameSize.HEIGHT.getValue()/20);
		this.add(surname);
		
		this.btnLogin = new JButton("LogIn");
		this.btnLogin.setBounds((int)(FrameSize.WIDTH.getValue()/5), (int)(FrameSize.HEIGHT.getValue()/2.6), FrameSize.WIDTH.getValue()/6, FrameSize.HEIGHT.getValue()/15);
		this.add(btnLogin);

		this.btnReg = new JButton("Registrati");
		this.btnReg.setBounds((int)(FrameSize.WIDTH.getValue()/1.75), (int)(FrameSize.HEIGHT.getValue()/2.6), FrameSize.WIDTH.getValue()/6, FrameSize.HEIGHT.getValue()/15);
		this.add(btnReg);
		
		this.btnRetMenu = new JButton("Pagina precedente");
		this.btnRetMenu.setBounds((int)(FrameSize.WIDTH.getValue()/1.4), (int)(FrameSize.HEIGHT.getValue()/1.3), (int)(FrameSize.WIDTH.getValue()/4.5), FrameSize.HEIGHT.getValue()/10);
		this.add(btnRetMenu);
		
		
		
		
		
		this.bluette = new Color (171, 205, 239);
		this.setBackground(bluette);
		
		this.setLayout(null);
		this.setVisible(false);
	}

	@Override
	public JPanel getPanelPurchase() {
		return this;
	}

	@Override
	public JButton getBtnRetMenu() {
		return this.btnRetMenu;
	}

	@Override
	public JButton getBtnLogin() {
		return this.btnLogin;
	}

	@Override
	public JButton getBtnReg() {
		return this.btnReg;
	}

	@Override
	public String getUser() {
		return this.username.getText();
	}

	@Override
	public String getPass() {
		return this.password.getText();
	}

	@Override
	public String getUser2() {
		return this.username2.getText();
	}

	@Override
	public String getPass2() {
		return this.password2.getText();
	}

	@Override
	public String getSurname() {
		return this.surname.getText();
	}
	
	@Override
	public String getName() {
		return this.name.getText();
	}


	
}

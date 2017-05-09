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

	private final JLabel labPurchase;
	
	private final JLabel labCard;
	private final JLabel labOwner;
	private final JLabel labDate;
	private final JLabel labCvc;
	private final JTextField Owner;
	private final JTextField Card;
	private final JTextField Date;
	private final JTextField Cvc;
	
	private final JButton btnLogin;
	private final JButton btnReg;
	private final JButton btnPay;
	
	private JLabel labWelcome;
	
	private final JButton btnRetMenu;
	private final Color bluette;

	
	public PanelPurchaseImpl(){
		
		this.labTitle1 = new JLabel("Sei già registrato? Accedi");
		this.labTitle1.setBounds((int)(FrameSize.WIDTH.getValue()/15), (int)(FrameSize.HEIGHT.getValue()/65), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/10);
		this.labTitle1.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/35));
		this.labTitle1.setForeground(Color.RED);
		this.add(labTitle1);
		
		this.labTitle2 = new JLabel("Registrati come nuovo utente");
		this.labTitle2.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/65), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/10);
		this.labTitle2.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/35));
		this.labTitle2.setForeground(Color.RED);
		this.add(labTitle2);
		
		this.labUser = new JLabel("Username");
		this.labUser.setBounds((int)(FrameSize.WIDTH.getValue()/15), (int)(FrameSize.HEIGHT.getValue()/10), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/20);
		this.labUser.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/40));
		this.add(labUser);
		
		this.username = new JTextField();
		this.username.setBounds((int)(FrameSize.WIDTH.getValue()/4), (int)(FrameSize.HEIGHT.getValue()/10), FrameSize.WIDTH.getValue()/5, FrameSize.HEIGHT.getValue()/20);
		this.add(username);
		
		this.labUser2 = new JLabel("Username");
		this.labUser2.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/10), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/20);
		this.labUser2.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/40));
		this.add(labUser2);
		
		this.username2 = new JTextField();
		this.username2.setBounds((int)(FrameSize.WIDTH.getValue()/1.5), (int)(FrameSize.HEIGHT.getValue()/10), FrameSize.WIDTH.getValue()/5, FrameSize.HEIGHT.getValue()/20);
		this.add(username2);
		
		this.labPass = new JLabel("Password");
		this.labPass.setBounds((int)(FrameSize.WIDTH.getValue()/15), (int)(FrameSize.HEIGHT.getValue()/6.4), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/20);
		this.labPass.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/40));
		this.add(labPass);
		
		this.password = new JPasswordField();
		this.password.setBounds((int)(FrameSize.WIDTH.getValue()/4), (int)(FrameSize.HEIGHT.getValue()/6.4), FrameSize.WIDTH.getValue()/5, FrameSize.HEIGHT.getValue()/20);
		this.add(password);
		
		this.labPass2 = new JLabel("Password");
		this.labPass2.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/6.4), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/20);
		this.labPass2.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/40));
		this.add(labPass2);

		this.password2 = new JPasswordField();
		this.password2.setBounds((int)(FrameSize.WIDTH.getValue()/1.5), (int)(FrameSize.HEIGHT.getValue()/6.4), FrameSize.WIDTH.getValue()/5, FrameSize.HEIGHT.getValue()/20);
		this.add(password2);
		
		this.labName = new JLabel("Nome");
		this.labName.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/4.6), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/20);
		this.labName.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/40));
		this.add(labName);
		
		this.name = new JTextField();
		this.name.setBounds((int)(FrameSize.WIDTH.getValue()/1.5), (int)(FrameSize.HEIGHT.getValue()/4.6), FrameSize.WIDTH.getValue()/5, FrameSize.HEIGHT.getValue()/20);
		this.add(name);
		
		this.labSurname = new JLabel("Cognome");
		this.labSurname.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/3.6), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/20);
		this.labSurname.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/40));
		this.add(labSurname);
		
		this.surname = new JTextField();
		this.surname.setBounds((int)(FrameSize.WIDTH.getValue()/1.5), (int)(FrameSize.HEIGHT.getValue()/3.6), FrameSize.WIDTH.getValue()/5, FrameSize.HEIGHT.getValue()/20);
		this.add(surname);
		
		this.btnLogin = new JButton("Login");
		this.btnLogin.setBounds((int)(FrameSize.WIDTH.getValue()/5), (int)(FrameSize.HEIGHT.getValue()/2.9), FrameSize.WIDTH.getValue()/6, FrameSize.HEIGHT.getValue()/15);
		this.add(btnLogin);

		this.btnReg = new JButton("Registrati e accedi");
		this.btnReg.setBounds((int)(FrameSize.WIDTH.getValue()/1.75), (int)(FrameSize.HEIGHT.getValue()/2.9), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/15);
		this.add(btnReg);
		
		this.btnRetMenu = new JButton("Pagina precedente");
		this.btnRetMenu.setBounds((int)(FrameSize.WIDTH.getValue()/1.55), (int)(FrameSize.HEIGHT.getValue()/1.25), (int)(FrameSize.WIDTH.getValue()/4.5), FrameSize.HEIGHT.getValue()/15);
		this.add(btnRetMenu);
		
		this.labWelcome = new JLabel ();
		this.labWelcome.setBounds((int)(FrameSize.WIDTH.getValue()/15), (int)(FrameSize.HEIGHT.getValue()/2.3), FrameSize.WIDTH.getValue(), FrameSize.HEIGHT.getValue()/20);
		this.labWelcome.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/35));
		this.add(labWelcome);
		
		this.labPurchase = new JLabel ("Inserisci i dati della tua carta di credito per il pagamento");
		this.labPurchase.setBounds((int)(FrameSize.WIDTH.getValue()/15), (int)(FrameSize.HEIGHT.getValue()/2), FrameSize.WIDTH.getValue(), FrameSize.HEIGHT.getValue()/20);
		this.labPurchase.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/35));
		this.labPurchase.setForeground(Color.RED);
		this.add(labPurchase);
		
		this.labCard = new JLabel("Numero carta (16 cifre)");
		this.labCard.setBounds((int)(FrameSize.WIDTH.getValue()/15), (int)(FrameSize.HEIGHT.getValue()/1.8), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/20);
		this.labCard.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/40));
		this.add(labCard);
		
		this.Card = new JTextField();
		this.Card.setBounds((int)(FrameSize.WIDTH.getValue()/2.5), (int)(FrameSize.HEIGHT.getValue()/1.8), FrameSize.WIDTH.getValue()/3, FrameSize.HEIGHT.getValue()/20);
		this.add(Card);
		
		this.labOwner = new JLabel("Nome intestatario");
		this.labOwner.setBounds((int)(FrameSize.WIDTH.getValue()/15), (int)(FrameSize.HEIGHT.getValue()/1.62), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/20);
		this.labOwner.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/40));
		this.add(labOwner);
		
		this.Owner = new JTextField();
		this.Owner.setBounds((int)(FrameSize.WIDTH.getValue()/2.5), (int)(FrameSize.HEIGHT.getValue()/1.62), FrameSize.WIDTH.getValue()/3, FrameSize.HEIGHT.getValue()/20);
		this.add(Owner);
		
		this.labDate = new JLabel("Data di scadenza (mm/aaaa)");
		this.labDate.setBounds((int)(FrameSize.WIDTH.getValue()/15), (int)(FrameSize.HEIGHT.getValue()/1.48), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/20);
		this.labDate.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/40));
		this.add(labDate);
		
		this.Date = new JTextField();
		this.Date.setBounds((int)(FrameSize.WIDTH.getValue()/2.5), (int)(FrameSize.HEIGHT.getValue()/1.48), FrameSize.WIDTH.getValue()/3, FrameSize.HEIGHT.getValue()/20);
		this.add(Date);
		
		this.labCvc = new JLabel("CVC carta (3 cifre)");
		this.labCvc.setBounds((int)(FrameSize.WIDTH.getValue()/15), (int)(FrameSize.HEIGHT.getValue()/1.37), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/20);
		this.labCvc.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/40));
		this.add(labCvc);
		
		this.Cvc = new JTextField();
		this.Cvc.setBounds((int)(FrameSize.WIDTH.getValue()/2.5), (int)(FrameSize.HEIGHT.getValue()/1.37), FrameSize.WIDTH.getValue()/12, FrameSize.HEIGHT.getValue()/20);
		this.add(Cvc);
		
		this.btnPay = new JButton("Paga ora");
		this.btnPay.setBounds((int)(FrameSize.WIDTH.getValue()/5), (int)(FrameSize.HEIGHT.getValue()/1.25), FrameSize.WIDTH.getValue()/6, FrameSize.HEIGHT.getValue()/15);
		this.add(btnPay);
				
		this.bluette = new Color (171, 205, 239);
		this.setBackground(bluette);
		
		this.setLayout(null);
		this.setVisible(false);
	}

	public void addLabel(String name){
		this.labWelcome.setText("Benvenuto " + name + ", concludi il tuo acquisto");
	}
	public void deleteLabel(){
		this.labWelcome.setText("");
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

	@Override
	public String getOwner() {
		return this.Owner.getText();
	}

	@Override
	public String getCard() {
		return this.Card.getText();
	}

	@Override
	public String getDate() {
		return this.Date.getText();
	}

	@Override
	public String getCvc() {
		return this.Cvc.getText();
	}

	@Override
	public JButton getBtnPay() {
		return this.btnPay;
	}

	@Override
	public JTextField getTextUser() {
		return this.username;
	}

	@Override
	public JTextField getTextPass() {
		return this.password;
	}

	@Override
	public JTextField getTextUser2() {
		return this.username2;
	}

	@Override
	public JTextField getTextPass2() {
		return this.password2;
	}

	@Override
	public JTextField getTextName() {
		return this.name;
	}

	@Override
	public JTextField getTextSurname() {
		return this.surname;
	}

	@Override
	public JTextField getTextCard() {
		return this.Card;
	}

	@Override
	public JTextField getTextOwner() {
		return this.Owner;
	}

	@Override
	public JTextField getTextDate() {
		return this.Date;
	}

	@Override
	public JTextField getTextCvc() {
		return this.Cvc;
	}


	
}

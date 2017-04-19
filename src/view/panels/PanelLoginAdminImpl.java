package view.panels;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;

import javax.swing.ImageIcon;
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
	
	private final ImageIcon img;
	private final JLabel labelImg;
	
	public PanelLoginAdminImpl(){
		
		img = new ImageIcon("pictures/sfondo.jpg");
		Image scaledImage = img.getImage().getScaledInstance(FrameSize.WIDTH.getValue(), FrameSize.HEIGHT.getValue(), Image.SCALE_DEFAULT);
		img.setImage(scaledImage);	
		labelImg = new JLabel(img);
		this.labelImg.setBounds(0, 0, FrameSize.WIDTH.getValue(), FrameSize.HEIGHT.getValue());
		
		this.labLoginAdmin = new JLabel("LOGIN ADMIN");
	    this.labLoginAdmin.setBounds((int)(FrameSize.WIDTH.getValue()/15), (int)(FrameSize.HEIGHT.getValue()/25), FrameSize.WIDTH.getValue(), FrameSize.HEIGHT.getValue()/15);
	    this.labLoginAdmin.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/20));
		this.labLoginAdmin.setForeground(Color.RED);
	    this.labelImg.add(labLoginAdmin);
		
		this.labusername = new JLabel("Username");
		this.labusername.setBounds((int)(FrameSize.WIDTH.getValue()/6), (int)(FrameSize.HEIGHT.getValue()/5), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.labusername.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/25));
		this.labusername.setForeground(Color.RED);
		this.labelImg.add(labusername);
		
		this.labpassword = new JLabel("Password");
		this.labpassword.setBounds((int)(FrameSize.WIDTH.getValue()/6), (int)(FrameSize.HEIGHT.getValue()/3), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.labpassword.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/25));
		this.labpassword.setForeground(Color.RED);
		this.labelImg.add(labpassword);
		
		this.username = new JTextField();
		this.username.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/5), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.labelImg.add(username);
		//this.username.setColumns(10);
		
		this.password = new JPasswordField();
		this.password.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/3), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.labelImg.add(password);
		//this.password.setColumns(10);
		
		
		this.login = new JButton("LogIn");
		this.login.setBounds((int)(FrameSize.WIDTH.getValue()/5), (int)(FrameSize.HEIGHT.getValue()/1.3), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/10);
		this.labelImg.add(login);
		
		this.btnReturnMenu = new JButton("torna al menù");
		this.btnReturnMenu.setBounds((int)(FrameSize.WIDTH.getValue()/1.5), (int)(FrameSize.HEIGHT.getValue()/1.3), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/10);
		this.labelImg.add(btnReturnMenu);
		
		this.add(labelImg);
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

package view.panels;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import view.panels.interfaces.PanelBase;


public class PanelBaseImpl extends JPanel implements PanelBase{
	
	private static final long serialVersionUID = 1L;
	
	private final CardLayout cl;
	private final JPanel panelWelcome;
	
	private final JButton btnUser;
	private final JButton btnAdmin;
	private final JLabel benvenuto;
	
	private final ImageIcon img;
	private final JLabel labelImg;
	
	public PanelBaseImpl (){
		//PANNELLO BASE
		this.cl=new CardLayout();
		this.setLayout(cl);
		
		//PANNELLO DI INIZIO
		this.panelWelcome = new JPanel();			
	
		img = new ImageIcon("pictures/sfondo.jpg");
		Image scaledImage = img.getImage().getScaledInstance(FrameSize.WIDTH.getValue(), FrameSize.HEIGHT.getValue(), Image.SCALE_DEFAULT);
		img.setImage(scaledImage);	
		labelImg = new JLabel(img);
		
		this.labelImg.setBounds(0, 0, FrameSize.WIDTH.getValue(), FrameSize.HEIGHT.getValue());
		this.benvenuto = new JLabel ("Benvenuto in SkiCenter Manager");
		this.benvenuto.setBounds(FrameSize.WIDTH.getValue()/8, FrameSize.HEIGHT.getValue()/20, FrameSize.WIDTH.getValue(), FrameSize.HEIGHT.getValue()/10);
		this.benvenuto.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/20));
		this.benvenuto.setForeground(Color.RED);
		this.btnUser = new JButton ("Accedi come utente");
		this.btnUser.setBounds(FrameSize.WIDTH.getValue()/6, (int)(FrameSize.HEIGHT.getValue()/1.3), (int)(FrameSize.WIDTH.getValue()/3.3), FrameSize.HEIGHT.getValue()/10);
		//this.btnUser.setContentAreaFilled(false);
		this.btnAdmin = new JButton ("Accedi come Amministratore");
		this.btnAdmin.setBounds((int)(FrameSize.WIDTH.getValue()/1.8), (int)(FrameSize.HEIGHT.getValue()/1.3), (int)(FrameSize.WIDTH.getValue()/3.3), FrameSize.HEIGHT.getValue()/10);
		
		this.btnAdmin.setBorderPainted(false);
		this.btnUser.setBorderPainted(false);
		//this.btnAdmin.setBackground(Color.WHITE);
		
		this.labelImg.add(btnAdmin);
		this.labelImg.add(btnUser);
		this.labelImg.add(benvenuto);
		this.panelWelcome.add(labelImg);
		
		this.panelWelcome.setLayout(null);
		this.panelWelcome.setVisible(false);	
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

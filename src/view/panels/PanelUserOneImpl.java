package view.panels;

import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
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
	
	private final ImageIcon img;
	private final JLabel labelImg;
	private final ImageIcon imgCart;
	private final JButton btnCart;
	
	public PanelUserOneImpl(){
		
		img = new ImageIcon("pictures/sfondo.jpg");
		Image scaledImage = img.getImage().getScaledInstance(FrameSize.WIDTH.getValue(), FrameSize.HEIGHT.getValue(), Image.SCALE_DEFAULT);
		img.setImage(scaledImage);	
		labelImg = new JLabel(img);
		this.labelImg.setBounds(0, 0, FrameSize.WIDTH.getValue(), FrameSize.HEIGHT.getValue());
		
		this.btnRent = new JButton ("NOLEGGIO");
		this.btnRent.setBounds(FrameSize.WIDTH.getValue()/20, (int)(FrameSize.HEIGHT.getValue()/20), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/10);
		this.labelImg.add(btnRent);
		this.btnRent.setBorderPainted(false);
		
		this.btnBuy = new JButton ("ACQUISTI");
		this.btnBuy.setBounds(FrameSize.WIDTH.getValue()/20, (int)(FrameSize.HEIGHT.getValue()/5), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/10);
		this.labelImg.add(btnBuy);
		this.btnBuy.setBorderPainted(false);
		
		this.btnSkipass = new JButton ("SKIPASS");
		this.btnSkipass.setBounds(FrameSize.WIDTH.getValue()/20, (int)(FrameSize.HEIGHT.getValue()/2.8), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/10);
		this.labelImg.add(btnSkipass);
		this.btnSkipass.setBorderPainted(false);
		
		this.btnStorage = new JButton ("DEPOSITO");
		this.btnStorage.setBounds(FrameSize.WIDTH.getValue()/2, (int)(FrameSize.HEIGHT.getValue()/20), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/10);
		this.labelImg.add(btnStorage);
		this.btnStorage.setBorderPainted(false);
		
		this.btnInstructor = new JButton ("MAESTRO");
		this.btnInstructor.setBounds(FrameSize.WIDTH.getValue()/2, (int)(FrameSize.HEIGHT.getValue()/5), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/10);
		this.labelImg.add(btnInstructor);
		this.btnInstructor.setBorderPainted(false);
		
		this.btnTornaMenu = new JButton ("Torna al Menù");
		this.btnTornaMenu.setBounds((int)(FrameSize.WIDTH.getValue()/1.8), (int)(FrameSize.HEIGHT.getValue()/1.3), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/10);
		this.labelImg.add(btnTornaMenu);
		this.btnTornaMenu.setBorderPainted(false);
		
		imgCart = new ImageIcon("pictures/carrello.gif");
    	this.btnCart = new JButton(imgCart);
		Image scaledImages = imgCart.getImage().getScaledInstance(FrameSize.WIDTH.getValue()/12,(int)(FrameSize.HEIGHT.getValue()/10), Image.SCALE_DEFAULT);
		
		imgCart.setImage(scaledImages);	
		this.btnCart.setBounds((int)(FrameSize.WIDTH.getValue()/1.2), (int)(FrameSize.HEIGHT.getValue()/1.3), (int)(FrameSize.WIDTH.getValue()/12), FrameSize.HEIGHT.getValue()/10);
    	this.labelImg.add(btnCart);
		
		this.add(labelImg);
		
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

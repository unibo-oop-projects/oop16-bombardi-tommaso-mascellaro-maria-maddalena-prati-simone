package view.panels;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.util.Optional;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;


import model.admin.enums.Object2;
import view.panels.interfaces.PanelStorageDetails;

public class PanelStorageDetailsImpl extends JPanel implements PanelStorageDetails {

	private static final long serialVersionUID = 1L;
	private final Color bluette;
	private final ImageIcon imgCart;
	
	private final JButton btnPrice;
	private final JButton btnRetMenu;
	private final JButton btnAddCart;
	private final JButton btnCart;
	
	private ImageIcon img;
	private JLabel labImg;
	private JLabel labQuantity;
	private JLabel labTitle;
	private JLabel labPrice;
	private JLabel labDays;
	private JTextField days;
	private JTextField quantity;
	private Optional<Object2> obj;
	
	public PanelStorageDetailsImpl(){
		this.obj=Optional.empty();

		this.btnAddCart = new JButton ("Aggiungi al carrello");
		this.btnAddCart.setBounds((int)(FrameSize.WIDTH.getValue()/20), (int)(FrameSize.HEIGHT.getValue()/1.3), (int)(FrameSize.WIDTH.getValue()/4.5), FrameSize.HEIGHT.getValue()/10);
		this.add(btnAddCart);
		
		this.btnPrice = new JButton ("Calcola Prezzo");
		this.btnPrice.setBounds((int)(FrameSize.WIDTH.getValue()/3.3), (int)(FrameSize.HEIGHT.getValue()/1.3), (int)(FrameSize.WIDTH.getValue()/4.5), FrameSize.HEIGHT.getValue()/10);
		this.add(btnPrice);
		
		this.btnRetMenu = new JButton("Pagina precedente");
		this.btnRetMenu.setBounds((int)(FrameSize.WIDTH.getValue()/1.8), (int)(FrameSize.HEIGHT.getValue()/1.3), (int)(FrameSize.WIDTH.getValue()/4.5), FrameSize.HEIGHT.getValue()/10);
		this.add(btnRetMenu);
		
		imgCart = new ImageIcon(getClass().getResource("/pictures/carrello.gif"));
    	this.btnCart = new JButton(imgCart);
		Image scaledImage = imgCart.getImage().getScaledInstance(FrameSize.WIDTH.getValue()/12,(int)(FrameSize.HEIGHT.getValue()/10), Image.SCALE_DEFAULT);
		
		imgCart.setImage(scaledImage);	
		this.btnCart.setBounds((int)(FrameSize.WIDTH.getValue()/1.2), (int)(FrameSize.HEIGHT.getValue()/1.3), (int)(FrameSize.WIDTH.getValue()/12), FrameSize.HEIGHT.getValue()/10);
    	this.add(btnCart);
		
		this.bluette = new Color (171, 205, 239);
		this.setBackground(bluette);
		
		this.setLayout(null);
		this.setVisible(false);
		
	}
	
	public void addDetails(){
		this.img = new ImageIcon(getClass().getResource(obj.get().getObjectImage()));	
		Image scaledImage = img.getImage().getScaledInstance(FrameSize.WIDTH.getValue()/3, FrameSize.HEIGHT.getValue()/2, Image.SCALE_DEFAULT);
		img.setImage(scaledImage);	
		this.labImg = new JLabel(img);
		this.labImg.setBounds((int)(FrameSize.WIDTH.getValue()/15), (int)(FrameSize.HEIGHT.getValue()/15), (int)(FrameSize.WIDTH.getValue()/3), FrameSize.HEIGHT.getValue()/2);
		this.add(labImg);
		
		this.labTitle = new JLabel(obj.get().getObjectDescription());
		this.labTitle.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/20), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/15);
		this.labTitle.setFont(new Font("Tahoma",Font.PLAIN, FrameSize.WIDTH.getValue()/20));
		this.labTitle.setForeground(Color.RED);
		this.add(labTitle);
		
		
		this.labQuantity = new JLabel("Numero di articoli (1-10)");
		this.labQuantity.setBounds((int)(FrameSize.WIDTH.getValue()/2.2), (int)(FrameSize.HEIGHT.getValue()/5), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(labQuantity);
		
		this.quantity = new JTextField("1");
		this.quantity.setBounds((int)(FrameSize.WIDTH.getValue()/1.5), (int)(FrameSize.HEIGHT.getValue()/5), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(quantity);
		
		this.labDays = new JLabel("Numero giorni (1-20)");
		this.labDays.setBounds((int)(FrameSize.WIDTH.getValue()/2.2), (int)(FrameSize.HEIGHT.getValue()/3), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(labDays);
		
		this.days = new JTextField("1");
		this.days.setBounds((int)(FrameSize.WIDTH.getValue()/1.5), (int)(FrameSize.HEIGHT.getValue()/3), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(days);
		
		this.labPrice = new JLabel();
		this.labPrice.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/1.8), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/20);
		this.labPrice.setFont(new Font("Tahoma",Font.PLAIN, FrameSize.WIDTH.getValue()/35));
		this.add(labPrice);
	}
	
	public void removeDetails(){
		this.remove(labImg);
		this.remove(labTitle);
		this.remove(labQuantity);
		this.remove(quantity);
		this.remove(labPrice);
		this.remove(labDays);
		this.remove(days);
	}
	
	
	public void setObject(Object2 ob) {
		this.obj=Optional.of(ob);
	}
	public void resetObject() {
		this.obj=Optional.empty();
	}
	
	public void setPriceLabel(String s) {
		this.labPrice.setText("Prezzo = "+ s);
	}
	
	public void removePriceLabel(){
		this.labPrice.setText("");
	}

	@Override
	public JButton getBtnRetMenu() {
		return this.btnRetMenu;
	}

	@Override
	public JButton getBtnCart() {
		return this.btnCart;
	}

	@Override
	public JButton getBtnAddCart() {
		return this.btnAddCart;
	}

	@Override
	public JButton getPrice() {
		return this.btnPrice;
	}

	@Override
	public String getNumObj() {
		return this.quantity.getText();
	}

	@Override
	public Optional<Object2> getObj() {
		return this.obj;
	}

	@Override
	public String getNumDays() {
		return this.days.getText();
	}

	@Override
	public JPanel getPanelStorageDetails() {
		return this;
	}

	@Override
	public JTextField getTextDays() {
		return this.days;
	}

	@Override
	public JTextField getTextNum() {
		return this.quantity;
	}

}

package view.panels;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.util.Optional;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import controller.ControllerImpl;
import controller.interfaces.Controller;
import model.admin.enums.Object2;
import model.admin.enums.Season;
import view.panels.interfaces.PanelRentDetails;

public class PanelRentDetailsImpl extends JPanel implements PanelRentDetails {

	private static final long serialVersionUID = 1L;
	private final Controller ci;
	private final Color bluette;
	private final ImageIcon imgCart;
	
	private final JButton btnPrice;
	private final JButton btnRetMenu;
	private final JButton btnAddCart;
	private final JButton btnCart;
	
	private ImageIcon img;
	private JLabel labImg;
	private JLabel labSize;
	private JLabel labQuantity;
	private JLabel labTitle;
	private JLabel labPrice;
	private JLabel labSeason;
	private JComboBox<String> comboSeason;
	private JLabel labDays;
	private JTextField days;
	private JComboBox<String> comboSize;
	private JTextField quantity;
	private String[] Size = new String[] {"Small", "Medium", "Large"};
	
	private Optional<Object2> obj;

	public PanelRentDetailsImpl() {
		this.ci = new ControllerImpl();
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
		
		this.labSize = new JLabel("Seleziona la taglia");
		this.labSize.setBounds((int)(FrameSize.WIDTH.getValue()/2.2), (int)(FrameSize.HEIGHT.getValue()/5), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(labSize);
		
		this.comboSize = new JComboBox<String>(Size);
		this.comboSize.setBounds((int)(FrameSize.WIDTH.getValue()/1.5), (int)(FrameSize.HEIGHT.getValue()/5), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(comboSize);
		
		this.labSeason = new JLabel("Seleziona il periodo");
		this.labSeason.setBounds((int)(FrameSize.WIDTH.getValue()/2.2), (int)(FrameSize.HEIGHT.getValue()/3.7), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(labSeason);

		this.comboSeason = new JComboBox<String>();
		for(Season elem : ci.getSeasons()) {
			this.comboSeason.addItem(elem.getSeasonDetail());
		}	
		this.comboSeason.setBounds((int)(FrameSize.WIDTH.getValue()/1.5), (int)(FrameSize.HEIGHT.getValue()/3.7), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(comboSeason);
		
		this.labQuantity = new JLabel("Numero di articoli (1-10)");
		this.labQuantity.setBounds((int)(FrameSize.WIDTH.getValue()/2.2), (int)(FrameSize.HEIGHT.getValue()/3), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(labQuantity);
		
		this.quantity = new JTextField("1");
		this.quantity.setBounds((int)(FrameSize.WIDTH.getValue()/1.5), (int)(FrameSize.HEIGHT.getValue()/3), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(quantity);
		
		this.labDays = new JLabel("Inserisci la durata (1-20)");
		this.labDays.setBounds((int)(FrameSize.WIDTH.getValue()/2.2), (int)(FrameSize.HEIGHT.getValue()/2.5), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(labDays);
		
		this.days = new JTextField("1");
		this.days.setBounds((int)(FrameSize.WIDTH.getValue()/1.5), (int)(FrameSize.HEIGHT.getValue()/2.5), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(days);
		
		this.labPrice = new JLabel();
		this.labPrice.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/1.8), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/20);
		this.labPrice.setFont(new Font("Tahoma",Font.PLAIN, FrameSize.WIDTH.getValue()/35));
		this.add(labPrice);
	}
	
	public void removeDetails(){
		this.remove(labImg);
		this.remove(comboSize);
		this.remove(labTitle);
		this.remove(labSize);
		this.remove(labQuantity);
		this.remove(quantity);
		this.remove(labPrice);
		this.remove(labDays);
		this.remove(comboSeason);
		this.remove(labSeason);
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
	public void removePriceLabel() {
		this.labPrice.setText("");
	}

	@Override
	public JPanel getPanelRentDetails() {
		return this;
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
	public String getSeason() {
		return this.comboSeason.getSelectedItem().toString();
	}

	@Override
	public JTextField getTextDays() {
		return this.days;
	}

	@Override
	public JTextField getTextNum() {
		return this.quantity;
	}

	@Override
	public JComboBox<String> getComboSeason() {
		return this.comboSeason;
	}

	@Override
	public JComboBox<String> getComboSize() {
		return this.comboSize;
	}

}

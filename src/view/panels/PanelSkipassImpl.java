package view.panels;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import controller.ControllerImpl;
import controller.interfaces.Controller;
import model.admin.enums.Season;
import model.admin.enums.Skipass;
import view.panels.interfaces.PanelSkipass;

public class PanelSkipassImpl extends JPanel implements PanelSkipass {

	private static final long serialVersionUID = 1L;
	private final Controller ci;

	
	private final JLabel title;
	private final JLabel days;
	private final JLabel season;
	private final JLabel labPrice;
	private final JLabel number;
	
	private final ImageIcon imgCart;
	
	private final JComboBox<String> listDays;
	private final JComboBox<String> listSeason;
	private final JTextField quantity;
	
	private final Color bluette;
	
	private final JButton btnPrice;
	private final JButton btnRetMenu;
	private final JButton btnAddCart;
	private final JButton btnCart;
	
	public PanelSkipassImpl(){
    	this.ci = new ControllerImpl();

		this.title = new JLabel ("Acquista lo skipass per la tua vacanza");
		this.title.setBounds((int)(FrameSize.WIDTH.getValue()/8), (int)(FrameSize.HEIGHT.getValue()/20), (int)(FrameSize.WIDTH.getValue()/1.5), FrameSize.HEIGHT.getValue()/10);
		this.title.setFont(new Font("Tahoma",Font.PLAIN, FrameSize.WIDTH.getValue()/25));
		this.add(title);
		
		this.listDays = new JComboBox<String>();
		for(Skipass elem : ci.getSkipass()) {
			this.listDays.addItem(elem.getSkipassDescription());
		}	
				
		this.listSeason = new JComboBox<String>();
		for(Season elem : ci.getSeasons()) {
			this.listSeason.addItem(elem.getSeasonDetail());
		}	
		
		this.days = new JLabel ("Scegli la durata");
		this.days.setBounds((int)(FrameSize.WIDTH.getValue()/6), (int)(FrameSize.HEIGHT.getValue()/5), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(days);
		
		this.season = new JLabel ("Scegli il periodo");
		this.season.setBounds((int)(FrameSize.WIDTH.getValue()/6), (int)(FrameSize.HEIGHT.getValue()/3), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(season);
		
		this.listDays.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/5), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(listDays);
		
		this.listSeason.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/3), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(listSeason);
		
		this.number = new JLabel("Numero di skipass (1-10)");
		this.number.setBounds((int)(FrameSize.WIDTH.getValue()/6), (int)(FrameSize.HEIGHT.getValue()/2.15), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(number);
		
		this.quantity = new JTextField("1");
		this.quantity.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/2.15), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(quantity);
		
		this.labPrice = new JLabel();
		this.labPrice.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/1.8), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/10);
		this.labPrice.setFont(new Font("Tahoma",Font.PLAIN, FrameSize.WIDTH.getValue()/25));
		this.add(labPrice);
		
		this.btnAddCart = new JButton ("Aggiungi al carrello");
		this.btnAddCart.setBounds((int)(FrameSize.WIDTH.getValue()/20), (int)(FrameSize.HEIGHT.getValue()/1.3), (int)(FrameSize.WIDTH.getValue()/4.5), FrameSize.HEIGHT.getValue()/10);
		this.add(btnAddCart);
		
		this.btnPrice = new JButton ("Calcola prezzo");
		this.btnPrice.setBounds((int)(FrameSize.WIDTH.getValue()/3.3), (int)(FrameSize.HEIGHT.getValue()/1.3), (int)(FrameSize.WIDTH.getValue()/4.5), FrameSize.HEIGHT.getValue()/10);
		this.add(btnPrice);
		
		this.btnPrice.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				boolean exc = false;
				String price = null;
				String num = quantity.getText();
				Skipass sk = ci.getSkipass(listDays.getSelectedItem().toString());
				Season s = ci.getSeason(listSeason.getSelectedItem().toString());
				
				try {
					price=ci.getSkipassPrice(sk, num, s);
				} catch(IllegalArgumentException exception) {
					exc=true;
					JOptionPane.showMessageDialog(null, "Il numero di skipass deve essere compreso tra 1 e 10");
					labPrice.setText("");
					quantity.setText("1");
					listDays.setSelectedIndex(0);
					listSeason.setSelectedIndex(0);
				}
				if(!exc) {
					labPrice.setText(" Prezzo = "+price);
				}
			}
		});

		this.btnRetMenu = new JButton("Pagina precedente");
		this.btnRetMenu.setBounds((int)(FrameSize.WIDTH.getValue()/1.8), (int)(FrameSize.HEIGHT.getValue()/1.3), (int)(FrameSize.WIDTH.getValue()/4.5), FrameSize.HEIGHT.getValue()/10);
		this.add(btnRetMenu);
		
		this.btnRetMenu.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				labPrice.setText("");
				listDays.setSelectedIndex(0);
				listSeason.setSelectedIndex(0);
				quantity.setText("1");
			}
		});
		
		imgCart = new ImageIcon(getClass().getResource("/pictures/carrello.gif"));
    	this.btnCart = new JButton(imgCart);
		Image scaledImage = imgCart.getImage().getScaledInstance(FrameSize.WIDTH.getValue()/12,(int)(FrameSize.HEIGHT.getValue()/10), Image.SCALE_DEFAULT);
		
		imgCart.setImage(scaledImage);	
		this.btnCart.setBounds((int)(FrameSize.WIDTH.getValue()/1.2), (int)(FrameSize.HEIGHT.getValue()/1.3), (int)(FrameSize.WIDTH.getValue()/12), FrameSize.HEIGHT.getValue()/10);
    	this.add(btnCart);
    	
    	this.btnCart.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				labPrice.setText("");
				listDays.setSelectedIndex(0);
				listSeason.setSelectedIndex(0);
				quantity.setText("1");				
			}
		});
    	
		this.bluette = new Color (171, 205, 239);
		this.setBackground(bluette);
		
		this.setLayout(null);
		this.setVisible(false);
	}

	public void removeLabel(){
		this.labPrice.setText("");
	}
	
	@Override
	public JPanel getPanelSkipass() {
		return this;
	}

	@Override
	public JButton getBtnReturnMenu() {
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
	public String getNum() {
		return this.quantity.getText();
	}

	@Override
	public String getDay() {
		return this.listDays.getSelectedItem().toString();
	
	}

	@Override
	public String getSeason() {
		return this.listSeason.getSelectedItem().toString();
	}

	@Override
	public JTextField getTextNum() {
		return this.quantity;
	}

}

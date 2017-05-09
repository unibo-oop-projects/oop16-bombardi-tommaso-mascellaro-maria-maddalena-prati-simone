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
import model.admin.enums.Instructor;
import model.admin.enums.Season;
import view.panels.interfaces.PanelInstructor;

public class PanelInstructorImpl extends JPanel implements PanelInstructor {
	
	private static final long serialVersionUID = 1L;
	private final Controller ci;

	
	private final JLabel title;
	private final JLabel hours;
	private final JLabel person;
	private final JLabel labPrice;
	private final JLabel season;
	
	private JComboBox<String> listHours;
	private JComboBox<String> listSeason;
	private final JTextField numPerson;
	
	private final Color bluette;
	private final ImageIcon imgCart;
	
	private final JButton btnPrice;
	private final JButton btnRetMenu;
	private final JButton btnAddCart;
	private final JButton btnCart;
	
	public PanelInstructorImpl(){
		this.ci = new ControllerImpl();

		this.title = new JLabel ("Scegli il maestro per la tua lezione di sci o snowboard");
		this.title.setBounds((int)(FrameSize.WIDTH.getValue()/28), (int)(FrameSize.HEIGHT.getValue()/20), (int)(FrameSize.WIDTH.getValue()), FrameSize.HEIGHT.getValue()/10);
		this.title.setFont(new Font("Tahoma",Font.PLAIN, FrameSize.WIDTH.getValue()/25));
		this.add(title);
			
		this.hours = new JLabel ("Scegli il tipo di lezione");
		this.hours.setBounds((int)(FrameSize.WIDTH.getValue()/6), (int)(FrameSize.HEIGHT.getValue()/5), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(hours);
		
		this.listHours = new JComboBox<String>();
		for(Instructor elem : ci.getInstructors()) {
			this.listHours.addItem(elem.getInstructorDescription());
		}
		this.listHours.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/5), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(listHours);
		
		this.season = new JLabel("Scegli il periodo");
		this.season.setBounds((int)(FrameSize.WIDTH.getValue()/6), (int)(FrameSize.HEIGHT.getValue()/3), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(season);
		
		this.listSeason = new JComboBox<String>();
		for(Season elem : ci.getSeasons()) {
			this.listSeason.addItem(elem.getSeasonDetail());
		}	
		this.listSeason.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/3), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(listSeason);
		
		this.person = new JLabel ("Numero di partecipanti (1-4)");
		this.person.setBounds((int)(FrameSize.WIDTH.getValue()/6), (int)(FrameSize.HEIGHT.getValue()/2.15), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(person);
		
		this.numPerson = new JTextField("1");
		this.numPerson.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/2.15), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(numPerson);
		
		this.btnAddCart = new JButton ("Aggiungi al carrello");
		this.btnAddCart.setBounds((int)(FrameSize.WIDTH.getValue()/20), (int)(FrameSize.HEIGHT.getValue()/1.3), (int)(FrameSize.WIDTH.getValue()/4.5), FrameSize.HEIGHT.getValue()/10);
		this.add(btnAddCart);
		
		
		this.labPrice = new JLabel();
		this.labPrice.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/1.8), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/10);
		this.labPrice.setFont(new Font("Tahoma",Font.PLAIN, FrameSize.WIDTH.getValue()/25));
		this.add(labPrice);
		
		this.btnPrice = new JButton ("Calcola prezzo");
		this.btnPrice.setBounds((int)(FrameSize.WIDTH.getValue()/3.3), (int)(FrameSize.HEIGHT.getValue()/1.3), (int)(FrameSize.WIDTH.getValue()/4.5), FrameSize.HEIGHT.getValue()/10);
		this.add(btnPrice);
		
		this.btnPrice.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				boolean exc = false;
				String price = null;
				String per = numPerson.getText();
				Instructor ore = ci.getInstructor(listHours.getSelectedItem().toString());
				Season s = ci.getSeason(listSeason.getSelectedItem().toString());
				
				try {
					price=ci.getInstructorPrice(ore, per, s);
				} catch(IllegalArgumentException exception) {
					exc=true;
					JOptionPane.showMessageDialog(null, "Il numero di allievi deve essere compreso tra 1 e 4");
					numPerson.setText("1");
					labPrice.setText("");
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
				listSeason.setSelectedIndex(0);
				numPerson.setText("1");
				listHours.setSelectedIndex(0);
				labPrice.setText("");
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
				listSeason.setSelectedIndex(0);
				numPerson.setText("1");
				listHours.setSelectedIndex(0);
				labPrice.setText("");
			}
		});
		
		this.bluette = new Color (171, 205, 239);
		this.setBackground(bluette);
		
		this.setLayout(null);
		this.setVisible(false);
	}
	
	public void removePriceLabel(){
		this.labPrice.setText("");
	}

	@Override
	public JPanel getPanelInstructor() {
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
	public String getNum() {
		return this.numPerson.getText();
	}

	@Override
	public String getInstructor() {
		return listHours.getSelectedItem().toString();
		
	}

	@Override
	public String getSeason() {
		return listSeason.getSelectedItem().toString();
	}

	@Override
	public JTextField getTextNum() {
		return this.numPerson;
	}

}

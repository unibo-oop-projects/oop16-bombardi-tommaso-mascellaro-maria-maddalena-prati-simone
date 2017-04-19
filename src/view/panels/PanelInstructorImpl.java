package view.panels;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import controller.ControllerImpl;
import controller.interfaces.Controller;
import model.admin.Instructor;
import model.admin.Season;
import view.panels.interfaces.PanelInstructor;

public class PanelInstructorImpl extends JPanel implements PanelInstructor {
	
	private static final long serialVersionUID = 1L;
	private final Controller ci;

	
	private final JLabel title;
	private final JLabel hours;
	private final JLabel person;
	private final JLabel labPrice;
	private final JLabel season;
	
	private final JComboBox<String> listHours;
	private final JComboBox<String> listSeason;
	private final JTextField numPerson;
	
	private final Color bluette;
	
	private final JButton btnPrice;
	private final JButton btnRetMenu;
	private final JButton btnAddCart;
	
	public PanelInstructorImpl(){
		this.ci = new ControllerImpl();

		this.title = new JLabel ("Scegli il maestro per la tua lezione di sci o snowboard");
		this.title.setBounds((int)(FrameSize.WIDTH.getValue()/28), (int)(FrameSize.HEIGHT.getValue()/20), (int)(FrameSize.WIDTH.getValue()), FrameSize.HEIGHT.getValue()/10);
		this.title.setFont(new Font("Tahoma",Font.PLAIN, FrameSize.WIDTH.getValue()/25));
		this.add(title);
		
		this.listHours = new JComboBox<String>();
		for(Instructor elem : ci.getInstructors()) {
			this.listHours.addItem(elem.getInstructorDescription());
		}	
		
		this.numPerson = new JTextField("1");
		
		this.hours = new JLabel ("Scegli la durata");
		this.hours.setBounds((int)(FrameSize.WIDTH.getValue()/6), (int)(FrameSize.HEIGHT.getValue()/5), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(hours);
		
		this.person = new JLabel ("Inserisci i partecipanti (1-4)");
		this.person.setBounds((int)(FrameSize.WIDTH.getValue()/6), (int)(FrameSize.HEIGHT.getValue()/3), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(person);
		
		this.listHours.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/5), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(listHours);
		
		this.numPerson.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/3), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(numPerson);
		
		this.season = new JLabel("Scegli il periodo");
		this.season.setBounds((int)(FrameSize.WIDTH.getValue()/6), (int)(FrameSize.HEIGHT.getValue()/2.15), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(season);
		
		this.listSeason = new JComboBox<String>();
		for(Season elem : ci.getSeasons()) {
			this.listSeason.addItem(elem.getSeasonDetail());
		}	
		this.listSeason.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/2.15), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/20);
		this.add(listSeason);
		
		this.btnRetMenu = new JButton("Pagina precedente");
		this.btnRetMenu.setBounds((int)(FrameSize.WIDTH.getValue()/1.5), (int)(FrameSize.HEIGHT.getValue()/1.3), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/10);
		this.add(btnRetMenu);
		
		this.labPrice = new JLabel();
		this.labPrice.setBounds((int)(FrameSize.WIDTH.getValue()/2), (int)(FrameSize.HEIGHT.getValue()/1.8), FrameSize.WIDTH.getValue()/2, FrameSize.HEIGHT.getValue()/10);
		this.labPrice.setFont(new Font("Tahoma",Font.PLAIN, FrameSize.WIDTH.getValue()/25));
		this.add(labPrice);
		
		this.btnPrice = new JButton ("Calcola Prezzo");
		this.btnPrice.setBounds((int)(FrameSize.WIDTH.getValue()/2.68), (int)(FrameSize.HEIGHT.getValue()/1.3), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/10);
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
					JOptionPane.showMessageDialog(null, "IL NUMERO DI PERSONE DEVE ESSERE DA 1 A 4");
					labPrice.setText("");
				}
				if(!exc) {
					labPrice.setText(" Prezzo = "+price);
					btnAddCart.setEnabled(true);
				}
			}
		});
		
		this.btnAddCart = new JButton ("Aggiungi al carrello");
		this.btnAddCart.setBounds((int)(FrameSize.WIDTH.getValue()/12), (int)(FrameSize.HEIGHT.getValue()/1.3), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/10);
		this.add(btnAddCart);
		this.btnAddCart.setEnabled(false);
		
		
		this.bluette = new Color (171, 205, 239);
		this.setBackground(bluette);
		
		this.setLayout(null);
		this.setVisible(false);
	}

	@Override
	public JPanel getPanelInstructor() {
		return this;
	}

	@Override
	public JButton getBtnRetMenu() {
		return this.btnRetMenu;
	}

}

package view.panels;

import java.awt.Font;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

import view.panels.interfaces.PanelSkipass;

public class PanelSkipassImpl extends JPanel implements PanelSkipass {

	private static final long serialVersionUID = 1L;
	
	private final JLabel title;
	private final JLabel days;
	private final JLabel season;
	
	private final JComboBox<String> listDays;
	private final JComboBox<String> listSeason;
	
	private final JButton btnRetMenu;
	//private final String numDays;
	//private final String numSeason;

	public PanelSkipassImpl(){
		
		this.title = new JLabel ("Acquista lo skipass per la tua vacanza");
		this.title.setBounds(10, 10, 350, 30);
		this.title.setFont(new Font("Tahoma",Font.PLAIN, 20));
		this.add(title);
		
		List<String> numDays = new ArrayList<>(Arrays.asList("mezzagiornata", "1", "3", "7", "15"));
		List<String> numSeason = new ArrayList<>(Arrays.asList("alta stagione", "media", "bassa"));
		
		this.days = new JLabel ("Scegli il numero di giorni");
		this.days.setBounds(20, 85, 150, 20);
		this.add(days);
		
		this.season = new JLabel ("Scegli il periodo");
		this.season.setBounds(20, 130, 150, 20);
		this.add(season);
		
		this.listDays = new JComboBox<>();
		for(String elem : numDays) {
			this.listDays.addItem(elem);
		}		
		this.listDays.setBounds(280, 85, 100, 20);
		this.add(listDays);
		
		this.listSeason = new JComboBox<String>();
		/*for(OperationType elem : OperationType.values()) {
			this.listSeason.addItem(elem.getOperationDescription());
		}	*/
		for(String elem : numSeason){
			this.listSeason.addItem(elem);
		}
		this.listSeason.setBounds(280, 130, 100, 20);
		this.add(listSeason);
		
		this.btnRetMenu = new JButton("Torna al Menù");
		this.btnRetMenu.setBounds(300, 400, 150, 50);
		this.add(btnRetMenu);
		
		this.setLayout(null);
		this.setVisible(false);
	}

	@Override
	public JPanel getPanelSkipass() {
		return this;
	}

	@Override
	public JButton getBtnReturnMenu() {
		return this.btnRetMenu;
	}
}

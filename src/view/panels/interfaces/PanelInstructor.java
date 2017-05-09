package view.panels.interfaces;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;

public interface PanelInstructor {
	
	public JPanel getPanelInstructor();
	public JButton getBtnRetMenu();
	public JButton getBtnCart();
	public JButton getBtnAddCart();
	public String getNum();
	public String getInstructor();
	public String getSeason();
	public void removePriceLabel();
	public JTextField getTextNum();

}

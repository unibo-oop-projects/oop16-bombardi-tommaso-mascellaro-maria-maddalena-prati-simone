package view.panels.interfaces;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;

public interface PanelSkipass {
	public JPanel getPanelSkipass();
	public JButton getBtnReturnMenu();
	public JButton getBtnCart();
	public JButton getBtnAddCart();
	public String getNum();
	public String getDay();
	public String getSeason();
	public JTextField getTextNum();
	public void removeLabel();


}

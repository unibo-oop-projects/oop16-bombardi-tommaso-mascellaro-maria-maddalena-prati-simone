package view.panels.interfaces;


import java.util.Optional;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JTextField;

import model.admin.enums.Object1;

public interface PanelBuyDetails {
	public JPanel getPanelBuyDetails();
	public JButton getBtnRetMenu();
	public JButton getBtnCart();
	public JButton getBtnAddCart();
	public JButton getPrice();
	public String getNumObj();
	public Optional<Object1> getObj();
	public void setObject(Object1 ob);
	public void resetObject();
	public void addDetails();
	public void removeDetails();
	public void setPriceLabel(String s);
	public JTextField getTextNum();
	public void removeLabel();
	public JComboBox<String> getComboSize();
}

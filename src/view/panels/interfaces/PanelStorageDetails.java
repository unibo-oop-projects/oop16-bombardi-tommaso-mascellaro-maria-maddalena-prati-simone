package view.panels.interfaces;

import java.util.Optional;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;

import model.admin.enums.Object2;

public interface PanelStorageDetails {
	public JPanel getPanelStorageDetails();
	public JButton getBtnRetMenu();
	public JButton getBtnCart();
	public JButton getBtnAddCart();
	public JButton getPrice();
	public String getNumObj();
	public String getNumDays();
	public Optional<Object2> getObj();
	public void setObject(Object2 ob);
	public void resetObject();
	public void addDetails();
	public void removeDetails();
	public void setPriceLabel(String s);
	public JTextField getTextDays();
	public JTextField getTextNum();
	public void removePriceLabel();
}

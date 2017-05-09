package view.panels.interfaces;

import java.util.Optional;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JTextField;

import model.admin.enums.Object2;

public interface PanelRentDetails {
	public JPanel getPanelRentDetails();
	public JButton getBtnRetMenu();
	public JButton getBtnCart();
	public JButton getBtnAddCart();
	public JButton getPrice();
	public String getNumObj();
	public String getNumDays();
	public String getSeason();
	public Optional<Object2> getObj();
	public void setObject(Object2 ob);
	public void resetObject();
	public void addDetails();
	public void removeDetails();
	public void setPriceLabel(String s);
	public void removePriceLabel();
	public JTextField getTextDays();
	public JTextField getTextNum();
	public JComboBox<String> getComboSeason();
	public JComboBox<String> getComboSize();
}

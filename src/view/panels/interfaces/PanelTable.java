package view.panels.interfaces;

import javax.swing.JButton;
import javax.swing.JPanel;

import model.admin.enums.Operation;

public interface PanelTable {
	
	public void createTable();
	public void resetUsername();
	public void resetType();
	public void setUsername(String username);
	public void setType(Operation type);
	public void deleteTable();
	
	public JPanel getPanelTable();
	public JButton getBtnRetMenu();
}

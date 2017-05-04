package view.panels.interfaces;

import java.util.Map;

import javax.swing.JButton;
import javax.swing.JPanel;

import model.admin.enums.Object2;

public interface PanelStorage {
	public JPanel getPanelStorage();
	public JButton getBtnReturnMenu();
	public JButton getBtnCart();
	public Map<JButton, Object2> getBtnObj();
}

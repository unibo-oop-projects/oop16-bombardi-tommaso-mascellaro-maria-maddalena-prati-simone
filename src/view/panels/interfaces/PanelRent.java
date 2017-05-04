package view.panels.interfaces;

import java.util.Map;

import javax.swing.JButton;
import javax.swing.JPanel;

import model.admin.enums.Object2;

public interface PanelRent {
	public JPanel getPanelRent();
	public JButton getBtnReturnMenu();
	public JButton getBtnCart();
	public Map<JButton, Object2> getBtnObj();
}

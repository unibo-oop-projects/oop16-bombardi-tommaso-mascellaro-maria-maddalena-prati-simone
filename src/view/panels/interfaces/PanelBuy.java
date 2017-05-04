package view.panels.interfaces;

import java.util.Map;

import javax.swing.JButton;
import javax.swing.JPanel;

import model.admin.enums.Object1;

public interface PanelBuy {
	public JPanel getPanelBuy();
	public JButton getBtnRetMenu();
	public JButton getBtnCart();
	public Map<JButton, Object1> getBtnObj();
}

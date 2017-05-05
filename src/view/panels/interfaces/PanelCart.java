package view.panels.interfaces;

import javax.swing.JButton;
import javax.swing.JPanel;

import model.admin.Pair;

public interface PanelCart {
	
	public JPanel getPanelCart();
	public JButton getBtnRetMenu();
	public JButton getBtnFinishOp();
	public void addTableRow(Integer num,  Pair<String, Pair<String, String>> price);
	public void deleteTable();

}

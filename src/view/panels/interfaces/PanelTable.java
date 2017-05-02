package view.panels.interfaces;

import javax.swing.JButton;
import javax.swing.JPanel;

import model.admin.Pair;

public interface PanelTable {
	
	public void addTableRow(Pair<Integer, String> oper, String descr, String detail, Pair<String, String> gain);
	public void deleteTable();
	public JPanel getPanelTable();
	public JButton getBtnRetMenu();
}

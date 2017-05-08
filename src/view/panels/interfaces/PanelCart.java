package view.panels.interfaces;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;

import model.admin.Pair;

public interface PanelCart {
	
	public JPanel getPanelCart();
	public JButton getBtnRetMenu();
	public JButton getBtnFinishOp();
	public JButton getBtnDeleteCart();
	public JButton getBtnDeleteOperation();
	public JTextField getOp();
	public void addTableRow(Integer num,  Pair<String, Pair<String, String>> price);
	public void deleteOp(Integer i);
	public void deleteTable();
	public String getOperationDelete();
	public void addLabelPrice(String price);

}

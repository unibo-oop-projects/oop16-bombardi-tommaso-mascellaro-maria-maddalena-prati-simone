package view.panels.interfaces;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;

public interface PanelPurchase {
	
	public JPanel getPanelPurchase();
	public JButton getBtnRetMenu();
	public JButton getBtnLogin();
	public JButton getBtnReg();
	public String getUser();
	public String getPass();
	public String getUser2();
	public String getPass2();
	public String getSurname();
	public String getName();
	
	public void addLabel(String name);
	public void deleteLabel();
	public String getOwner();
	public String getCard();
	public String getDate();
	public String getCvc();
	public JButton getBtnPay();
	
	public JTextField getTextUser();
	public JTextField getTextPass();
	public JTextField getTextUser2();
	public JTextField getTextPass2();
	public JTextField getTextName();
	public JTextField getTextSurname();
	public JTextField getTextCard();
	public JTextField getTextOwner();
	public JTextField getTextDate();
	public JTextField getTextCvc();


}

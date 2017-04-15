package view.panels.interfaces;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;

public interface PanelLoginAdmin {
	JPanel getLoginAdminPanel();
	JTextField getUsername();
	JTextField getPassword();
	JButton getBtnLogin();
	JButton getBtnReturnMenu();
}

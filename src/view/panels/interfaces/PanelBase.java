package view.panels.interfaces;

import javax.swing.JButton;
import javax.swing.JPanel;

public interface PanelBase {

	JPanel getPanelBase();
	JPanel getPanelUser();
	JPanel getPanelAdmin();
	JPanel getPanelWelcome();
	
	JButton getUserPanel();
	JButton getAdminPanel();
	
}

package view.panels.interfaces;

import javax.swing.JButton;
import javax.swing.JPanel;

import model.admin.Pair;

public interface PanelAdminOne {
	
	public JPanel getPanelAdminOne();
	public JButton getBtnRetMenu();
	public JButton getBtnAllOperation();
	public JButton getBtnOperationUser();
	public JButton getBtnOperationType();
	public JButton getBtnOperationUserType();
	public JButton getBtnLogout();
    public void setLabel(Pair<String, String> gain);
    public void addLabelAmm (String name);
}

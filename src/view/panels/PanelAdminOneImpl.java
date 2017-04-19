package view.panels;

import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import controller.ControllerImpl;
import controller.interfaces.Controller;
import view.panels.interfaces.PanelAdminOne;

public class PanelAdminOneImpl extends JPanel implements PanelAdminOne{

	private static final long serialVersionUID = 1L;
	private final Controller ci = new ControllerImpl();
	private final JLabel title;
	private final JLabel labgain;
	private final JLabel labgain1;
	private final JButton btnRetMenu;
	private final JButton btnAllOperation;
	private final JButton btnOperationUser;
	private final JButton btnOperationType;
	private final JButton btnOperationUserType;
	
    public PanelAdminOneImpl() {
    	
    	this.title = new JLabel ("Scegli cosa visualizzare:");
    	this.title.setBounds(20, 20, 460, 70);
		this.title.setFont(new Font("Tahoma", Font.PLAIN, 30));
		this.add(title);
        
    	this.btnAllOperation = new JButton("Tutte le operazioni");
		this.btnAllOperation.setBounds(20, 110, 460, 30);
		this.btnAllOperation.setFont(new Font("Tahoma", Font.PLAIN, 20));
		this.btnAllOperation.setOpaque(true);
		this.add(btnAllOperation);
		
		this.btnOperationType = new JButton("Operazioni per tipo");
		this.btnOperationType.setBounds(20, 160, 460, 30);
		this.btnOperationType.setFont(new Font("Tahoma", Font.PLAIN, 20));
		this.add(btnOperationType);
		
		this.btnOperationUser = new JButton("Operazioni per utente");
		this.btnOperationUser.setBounds(20, 210, 460, 30);
		this.btnOperationUser.setFont(new Font("Tahoma", Font.PLAIN, 20));
		this.add(btnOperationUser);
    	
		this.btnOperationUserType = new JButton("Operazioni per utente e tipo");
		this.btnOperationUserType.setBounds(20, 260, 460, 30);
		this.btnOperationUserType.setFont(new Font("Tahoma", Font.PLAIN, 20));
		this.add(btnOperationUserType);
		
		this.labgain = new JLabel ("Incasso totale del negozio:"+ci.getTotalGain().getX()+"€");
    	this.labgain.setBounds(20, 310, 460, 30);
		this.labgain.setFont(new Font("Tahoma", Font.PLAIN, 20));
		this.add(labgain);
		
		this.labgain1 = new JLabel ("Guadagno totale del negozio:"+ci.getTotalGain().getY()+"€");
    	this.labgain1.setBounds(20, 340, 460, 30);
		this.labgain1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		this.add(labgain1);
		
		
		
    	this.btnRetMenu = new JButton("Torna al Menù");
		this.btnRetMenu.setBounds((int)(FrameSize.WIDTH.getValue()/1.5), (int)(FrameSize.HEIGHT.getValue()/1.3), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/10);
		this.add(btnRetMenu);
		
		this.setLayout(null);
		this.setVisible(false);
    }
      
	@Override
	public JPanel getPanelAdminOne() {
		return this;
	}

	@Override
	public JButton getBtnRetMenu() {
		return this.btnRetMenu;
	}

	@Override
	public JButton getBtnAllOperation() {
		return this.btnAllOperation;
	}
	
	@Override
	public JButton getBtnOperationUser() {
		return this.btnOperationUser;
	}

	@Override
	public JButton getBtnOperationType() {
		return this.btnOperationType;
	}

	@Override
	public JButton getBtnOperationUserType() {
		return this.btnOperationUserType;
	}
	
}

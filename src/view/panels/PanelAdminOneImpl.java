package view.panels;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import model.admin.Pair;
import view.panels.interfaces.PanelAdminOne;

public class PanelAdminOneImpl extends JPanel implements PanelAdminOne{

	private static final long serialVersionUID = 1L;
	private final JLabel title;
	private final JLabel labNameAmm;
	private JLabel labgain;
	private JLabel labgain1;
	private final JButton btnRetMenu;
	private final JButton btnAllOperation;
	private final JButton btnOperationUser;
	private final JButton btnOperationType;
	private final JButton btnOperationUserType;
	private final JButton btnLogout;
	private final Color bluette;
	
    public PanelAdminOneImpl() {
    	
    	this.labNameAmm = new JLabel ();
    	this.labNameAmm.setBounds((int)(FrameSize.WIDTH.getValue()/15), (int)(FrameSize.HEIGHT.getValue()/45), (int)(FrameSize.WIDTH.getValue()/1.5), FrameSize.HEIGHT.getValue()/10);
		this.labNameAmm.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/35));
		this.add(labNameAmm);
    	
    	this.title = new JLabel ("Scegli cosa visualizzare:");
    	this.title.setBounds((int)(FrameSize.WIDTH.getValue()/15), (int)(FrameSize.HEIGHT.getValue()/15), (int)(FrameSize.WIDTH.getValue()/1.5), FrameSize.HEIGHT.getValue()/10);
		this.title.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/35));
		this.add(title);
        
    	this.btnAllOperation = new JButton("Tutte le operazioni");
		this.btnAllOperation.setBounds((int)(FrameSize.WIDTH.getValue()/15), (int)(FrameSize.HEIGHT.getValue()/6), (int)(FrameSize.WIDTH.getValue()/1.2), (int)(FrameSize.HEIGHT.getValue()/15));
		this.btnAllOperation.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/30));
		this.btnAllOperation.setOpaque(true);
		this.add(btnAllOperation);
		
		this.btnOperationType = new JButton("Operazioni per tipo");
		this.btnOperationType.setBounds((int)(FrameSize.WIDTH.getValue()/15), (int)(FrameSize.HEIGHT.getValue()/3.6), (int)(FrameSize.WIDTH.getValue()/1.2), (int)(FrameSize.HEIGHT.getValue()/15));
		this.btnOperationType.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/30));
		this.add(btnOperationType);
		
		this.btnOperationUser = new JButton("Operazioni per utente");
		this.btnOperationUser.setBounds((int)(FrameSize.WIDTH.getValue()/15), (int)(FrameSize.HEIGHT.getValue()/2.55), (int)(FrameSize.WIDTH.getValue()/1.2), (int)(FrameSize.HEIGHT.getValue()/15));
		this.btnOperationUser.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/30));
		this.add(btnOperationUser);
    	
		this.btnOperationUserType = new JButton("Operazioni per utente e tipo");
		this.btnOperationUserType.setBounds((int)(FrameSize.WIDTH.getValue()/15), (int)(FrameSize.HEIGHT.getValue()/2), (int)(FrameSize.WIDTH.getValue()/1.2), (int)(FrameSize.HEIGHT.getValue()/15));
		this.btnOperationUserType.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/30));
		this.add(btnOperationUserType);
		
		this.labgain = new JLabel ("");
    	this.labgain.setBounds((int)(FrameSize.WIDTH.getValue()/15), (int)(FrameSize.HEIGHT.getValue()/1.7), (int)(FrameSize.WIDTH.getValue()/1.2), (int)(FrameSize.HEIGHT.getValue()/15));
		this.labgain.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/30));
		this.add(labgain);
		
		this.labgain1 = new JLabel ("");
    	this.labgain1.setBounds((int)(FrameSize.WIDTH.getValue()/15), (int)(FrameSize.HEIGHT.getValue()/1.5), (int)(FrameSize.WIDTH.getValue()/1.2), (int)(FrameSize.HEIGHT.getValue()/15));
		this.labgain1.setFont(new Font("Tahoma", Font.PLAIN, FrameSize.WIDTH.getValue()/30));
		this.add(labgain1);
		
    	this.btnRetMenu = new JButton("Torna al menù");
		this.btnRetMenu.setBounds((int)(FrameSize.WIDTH.getValue()/1.5), (int)(FrameSize.HEIGHT.getValue()/1.3), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/10);
		this.add(btnRetMenu);
		
		this.btnLogout = new JButton("Logout");
		this.btnLogout.setBounds((int)(FrameSize.WIDTH.getValue()/2.5), (int)(FrameSize.HEIGHT.getValue()/1.3), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/10);
		this.add(btnLogout);
		
		this.bluette = new Color (171, 205, 239);
		this.setBackground(bluette);
				
		this.setLayout(null);
		this.setVisible(false);
    }
    
    public void setLabel(Pair<String, String> gain) {
    	this.labgain.setText("Incasso totale del negozio:"+gain.getX());		
		this.labgain1.setText("Guadagno totale del negozio:"+gain.getY());
    	
	}
    
    public void addLabelAmm (String name){
    	this.labNameAmm.setText("Benvenuto "+name);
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

	@Override
	public JButton getBtnLogout() {
		return this.btnLogout;
	}
	
}

package view.panels;


import java.awt.BorderLayout;
import java.util.Optional;
import java.util.Set;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import controller.ControllerImpl;
import controller.interfaces.Controller;
import model.admin.Pair;
import model.admin.enums.Operation;
import view.panels.interfaces.PanelTable;

public class PanelTableImpl extends JPanel implements PanelTable {

	private static final long serialVersionUID = 1L;
	private final Controller ci;
	private final JButton btnRetMenu;
	private final BorderLayout bl;
	
	private JTable table;
	private DefaultTableModel model;	
	private Set<Pair<Integer, String>> col;
	private Optional<Operation> type;
	private Optional<String> username;
	private JScrollPane sp;
	
	public PanelTableImpl() {
		this.ci  = new ControllerImpl();
		this.bl = new BorderLayout();
		this.setLayout(bl);		
        this.btnRetMenu = new JButton("Pagina precedente");
		this.btnRetMenu.setBounds((int)(FrameSize.WIDTH.getValue()/1.5), (int)(FrameSize.HEIGHT.getValue()/1.3), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/10);
		this.add(btnRetMenu, BorderLayout.SOUTH);
		this.model = new DefaultTableModel();
		model.addColumn("Op. numero"); 
		model.addColumn("Username"); 
		model.addColumn("Tipo op."); 
		model.addColumn("Dettaglio op."); 
		model.addColumn("Incasso op. €"); 
		model.addColumn("Guadagno op. €");
		this.table = new JTable(model);
		this.table.setEnabled(false);
		this.table.setBounds(0, 0, FrameSize.WIDTH.getValue()*2, FrameSize.HEIGHT.getValue()/25);	
		this.sp=new JScrollPane(table); 
		this.add(sp, BorderLayout.CENTER);	
		
		this.setBounds(0, 0, FrameSize.WIDTH.getValue(), FrameSize.HEIGHT.getValue());
        this.setVisible(false);
	}
	
	public void createTable() {
		if(!this.type.isPresent()&&!this.username.isPresent()) {
			this.col=ci.getAllOperations();
		}
		else if(!this.type.isPresent()&&this.username.isPresent()) {
			this.col=ci.getUserOperations(this.username.get());
		}
		else if(this.type.isPresent()&&!this.username.isPresent()) {
			this.col=ci.getTypeOperations(this.type.get());
		}
		else {
			this.col=ci.getUserAndTypeOperations(this.username.get(), this.type.get());
		}
		for(Pair<Integer, String> op : col) {
			model.addRow(new Object[]{op.getX(), op.getY(), ci.getOperationDescription(op),
	   			ci.getOperationDetail(op), ci.getOperationGain(op).getX(), ci.getOperationGain(op).getY()});
		}
	}
	
	public void deleteTable() {
		for(int i=this.col.size()-1; i>=0; i--) {
			model.removeRow(i);
		}
	}

	public void resetUsername() {
		this.username=Optional.empty();
	}
	public void resetType() {
		this.type=Optional.empty();
	}
	public void setUsername(String username) {
		this.username=Optional.of(username);
	}
	public void setType(Operation type) {
		this.type=Optional.of(type);
	}


	@Override
	public JPanel getPanelTable() {
		return this;
	}

	@Override
	public JButton getBtnRetMenu() {
		return this.btnRetMenu;
	}
	
}

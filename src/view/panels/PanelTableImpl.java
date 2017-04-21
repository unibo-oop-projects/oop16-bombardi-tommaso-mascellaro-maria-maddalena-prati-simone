package view.panels;


import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import controller.ControllerImpl;
import controller.interfaces.Controller;
import model.admin.Pair;
import view.panels.interfaces.PanelTable;

public class PanelTableImpl extends JPanel implements PanelTable {

	private static final long serialVersionUID = 1L;
	private final Controller ci;
	private final JButton btnRetMenu;
	private final JTable table;
	private final JScrollPane sp;
	private final BorderLayout bl;
	
	public PanelTableImpl(){
		this.ci  = new ControllerImpl();
		this.bl = new BorderLayout();
		this.setLayout(bl);
		
		DefaultTableModel model = new DefaultTableModel(); 
		this.table = new JTable(model); 
		model.addColumn("Op. numero"); 
		model.addColumn("Username"); 
		model.addColumn("Tipo op."); 
		model.addColumn("Dettaglio op."); 
		model.addColumn("Incasso op. €"); 
		model.addColumn("Guadagno op. €"); 
		
		for(Pair<Integer, String> op : ci.getAllOperations()) {
			model.addRow(new Object[]{op.getX(), op.getY(), ci.getOperationDescription(op),
	   			ci.getOperationDetail(op), ci.getOperationGain(op).getX(), ci.getOperationGain(op).getY()});
		}
		        
        this.btnRetMenu = new JButton("Pagina precedente");
		this.btnRetMenu.setBounds((int)(FrameSize.WIDTH.getValue()/1.5), (int)(FrameSize.HEIGHT.getValue()/1.3), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/10);
		this.add(btnRetMenu, BorderLayout.SOUTH);
 
		this.table.setEnabled(false);
		this.table.setBounds(0, 0, FrameSize.WIDTH.getValue()*2, FrameSize.HEIGHT.getValue()/25);          
		this.sp=new JScrollPane(table); 
		this.add(sp, BorderLayout.CENTER); 
		this.setBounds(0, 0, FrameSize.WIDTH.getValue(), FrameSize.HEIGHT.getValue());
        this.setVisible(false);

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

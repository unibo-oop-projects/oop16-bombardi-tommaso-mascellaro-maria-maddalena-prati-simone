package view.panels;


import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import model.admin.Pair;
import view.panels.interfaces.PanelTable;

public class PanelTableImpl extends JPanel implements PanelTable {

	private static final long serialVersionUID = 1L;
	private final JButton btnRetMenu;
	private final BorderLayout bl;
	
	private JTable table;
	private DefaultTableModel model;
	private JScrollPane sp;
	
	private int count;
	
	public PanelTableImpl() {
		this.count = 0;
		this.bl = new BorderLayout();
		this.setLayout(bl);		
        this.btnRetMenu = new JButton("Pagina precedente");
		this.btnRetMenu.setBounds((int)(FrameSize.WIDTH.getValue()/1.5), (int)(FrameSize.HEIGHT.getValue()/1.3), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/10);
		this.add(btnRetMenu, BorderLayout.SOUTH);
		this.model = new DefaultTableModel();
		model.addColumn("Num op.");
		model.addColumn("Username"); 
		model.addColumn("Tipo op."); 
		model.addColumn("Dettaglio op."); 
		model.addColumn("Incasso op. €"); 
		model.addColumn("Guadagno op. €");
		
		this.table = new JTable(model);
		this.table.setEnabled(false);
		this.table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		table.getColumn("Num op.").setPreferredWidth(FrameSize.WIDTH.getValue()/12);
		table.getColumn("Username").setPreferredWidth(FrameSize.WIDTH.getValue()/10);
		table.getColumn("Tipo op.").setPreferredWidth(FrameSize.WIDTH.getValue()/5);
		table.getColumn("Dettaglio op.").setPreferredWidth((int)(FrameSize.WIDTH.getValue()/3.1));
		table.getColumn("Incasso op. €").setPreferredWidth(FrameSize.WIDTH.getValue()/7);
		table.getColumn("Guadagno op. €").setPreferredWidth(FrameSize.WIDTH.getValue()/7);

		this.table.setBounds(0, 0, FrameSize.WIDTH.getValue()*2, FrameSize.HEIGHT.getValue()/25);	
		this.sp=new JScrollPane(table); 
		this.add(sp, BorderLayout.CENTER);	
		
		this.setBounds(0, 0, FrameSize.WIDTH.getValue(), FrameSize.HEIGHT.getValue());
        this.setVisible(false);
	}
	
	public void addTableRow(Pair<Integer, String> oper, String descr, String detail, Pair<String, String> gain) {
		model.addRow(new Object[]{oper.getX(), oper.getY(), descr, detail, gain.getX(), gain.getY()});
		this.count++;
	}
	
	public void deleteTable() {
		for(int i=this.count-1; i>=0; i--) {
			model.removeRow(i);
		}
		this.count=0;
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

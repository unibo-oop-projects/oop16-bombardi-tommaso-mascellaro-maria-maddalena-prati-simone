package view.panels;

import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import model.admin.Pair;
import view.panels.interfaces.PanelCart;

public class PanelCartImpl extends JPanel implements PanelCart {

	private static final long serialVersionUID = 1L;

	private final JButton btnRetMenu;
	private final JButton btnFinishOp;
	
	private final Color bluette;
	private final BorderLayout bl;
	
	private JTable table;
	private DefaultTableModel model;
	private JScrollPane sp;
	
	private JPanel panelSouth;
	
	private int count;
		
	public PanelCartImpl(){
			
		this.count = 0;
		this.panelSouth = new JPanel();
		this.bl = new BorderLayout();
		this.setLayout(bl);		
		
      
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
		
		this.bluette = new Color (171, 205, 239);
		this.setBackground(bluette);
		this.btnFinishOp = new JButton("Concludi l'acquisto");
		this.btnFinishOp.setBounds((int)(FrameSize.WIDTH.getValue()/2.1), (int)(FrameSize.HEIGHT.getValue()/1.3), (int)(FrameSize.WIDTH.getValue()/4.5), FrameSize.HEIGHT.getValue()/10);
		this.panelSouth.add(btnFinishOp);
		
		this.btnRetMenu = new JButton("Pagina precedente");
		this.btnRetMenu.setBounds((int)(FrameSize.WIDTH.getValue()/1.4), (int)(FrameSize.HEIGHT.getValue()/1.3), (int)(FrameSize.WIDTH.getValue()/4.5), FrameSize.HEIGHT.getValue()/10);
		this.panelSouth.add(btnRetMenu);
		
		this.add(panelSouth, BorderLayout.SOUTH);
		//this.setLayout(null);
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
	public JPanel getPanelCart() {
		return this;
	}

	@Override
	public JButton getBtnRetMenu() {
		return this.btnRetMenu;
	}

	@Override
	public JButton getBtnFinishOp() {
		return this.btnFinishOp;
	}

}

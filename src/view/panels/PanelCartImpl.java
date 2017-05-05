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
		model.addColumn("Tipo op."); 
		model.addColumn("Dettaglio op.");
		model.addColumn("Costo op.");
		
		this.table = new JTable(model);
		this.table.setEnabled(false);
		table.getColumn("Num op.").setPreferredWidth(FrameSize.WIDTH.getValue()/12);
		table.getColumn("Tipo op.").setPreferredWidth(FrameSize.WIDTH.getValue()/5);
		table.getColumn("Dettaglio op.").setPreferredWidth((int)(FrameSize.WIDTH.getValue()/3.1));
		table.getColumn("Costo op.").setPreferredWidth(FrameSize.WIDTH.getValue()/7);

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
		this.setVisible(false);
	}
	
	public void addTableRow(Integer num,  Pair<String, Pair<String, String>> price) {
		model.addRow(new Object[]{num, price.getY().getX(), price.getY().getY(), price.getX()});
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

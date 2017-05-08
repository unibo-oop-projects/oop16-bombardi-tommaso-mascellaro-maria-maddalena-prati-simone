package view.panels;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import model.admin.Pair;
import view.panels.interfaces.PanelCart;

public class PanelCartImpl extends JPanel implements PanelCart {

	private static final long serialVersionUID = 1L;

	private final JButton btnRetMenu;
	private final JButton btnFinishOp;
	
	private final Color bluette;
	
	private JTable table;
	private DefaultTableModel model;
	private JScrollPane sp;
	
	private JLabel lab;
	private JLabel labPrice;
	private JTextField text;
	
	private JButton btnEmptyCart;
	private JButton btnDeleteOp;
	
	private JPanel panelSouth;
	
	private int count;
		
	public PanelCartImpl(){
			
		this.count = 0;
		this.panelSouth = new JPanel();
		GridBagLayout layout = new GridBagLayout();
		GridBagConstraints lim = new GridBagConstraints();
		this.setLayout(layout);		
		
		
		this.model = new DefaultTableModel();
		model.addColumn("Num op."); 
		model.addColumn("Tipo op."); 
		model.addColumn("Dettaglio op.");
		model.addColumn("Costo op.");
		
		this.table = new JTable(model);
		this.table.setEnabled(false);
		table.getColumn("Num op.").setPreferredWidth(FrameSize.WIDTH.getValue()/12);
		table.getColumn("Tipo op.").setPreferredWidth(FrameSize.WIDTH.getValue()/4);
		table.getColumn("Dettaglio op.").setPreferredWidth((int)(FrameSize.WIDTH.getValue()/4.1));
		table.getColumn("Costo op.").setPreferredWidth(FrameSize.WIDTH.getValue()/7);

		this.sp=new JScrollPane(table); 
		Component c0 = sp;
		lim.gridx = 0;
		lim.gridy = 0;
		lim.weightx = 1;
		lim.weighty = 1;
		lim.ipadx = FrameSize.WIDTH.getValue();
		lim.ipady = (int)(FrameSize.HEIGHT.getValue()/1.5);
		lim. fill = GridBagConstraints.NONE;
		lim.anchor = GridBagConstraints.NORTH;
		layout.setConstraints(c0, lim);
		this.add(c0);

		
		this.bluette = new Color (171, 205, 239);
		this.setBackground(bluette);
		
		this.lab = new JLabel("Operazione da eliminare");
		this.lab.setBounds(FrameSize.WIDTH.getValue()/20, FrameSize.HEIGHT.getValue()/60, FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/15);
		this.lab.setFont(new Font("Tahoma",Font.PLAIN, FrameSize.WIDTH.getValue()/50));
		this.panelSouth.add(lab);
		
		this.text = new JTextField();
		this.text.setBounds((int)(FrameSize.WIDTH.getValue()/3.8), FrameSize.HEIGHT.getValue()/60, FrameSize.WIDTH.getValue()/15, FrameSize.HEIGHT.getValue()/15);
		this.panelSouth.add(text);
		
		this.btnDeleteOp = new JButton("Elimina operazione");
		this.btnDeleteOp.setBounds((int)(FrameSize.WIDTH.getValue()/2.8), FrameSize.HEIGHT.getValue()/60, FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/15);
		this.panelSouth.add(btnDeleteOp);
		
		this.btnEmptyCart = new JButton("Svuota il carrello");
		this.btnEmptyCart.setBounds((int)(FrameSize.WIDTH.getValue()/1.5), FrameSize.HEIGHT.getValue()/60, FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/15);
		this.panelSouth.add(btnEmptyCart);
		
		this.labPrice = new JLabel ();
		this.labPrice.setBounds((int)(FrameSize.WIDTH.getValue()/20), FrameSize.HEIGHT.getValue()/8, FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/15);
		this.labPrice.setFont(new Font("Tahoma",Font.PLAIN, FrameSize.WIDTH.getValue()/35));
		this.panelSouth.add(labPrice);
		
		this.btnFinishOp = new JButton("Concludi l'acquisto");
		this.btnFinishOp.setBounds((int)(FrameSize.WIDTH.getValue()/2.8), FrameSize.HEIGHT.getValue()/8, FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/15);
		this.panelSouth.add(btnFinishOp);
				
		this.btnRetMenu = new JButton("Pagina precedente");
		this.btnRetMenu.setBounds((int)(FrameSize.WIDTH.getValue()/1.5), FrameSize.HEIGHT.getValue()/8, FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/15);
		this.panelSouth.add(btnRetMenu);
		
		Component c1 = panelSouth;
		lim.gridx = 0;
		lim.gridy = 1;
		lim.weightx = 1;
		lim.weighty = (int)(FrameSize.HEIGHT.getValue()/1.5);
		lim.ipadx = 0;
		lim.ipady = (int)(FrameSize.HEIGHT.getValue()/1.5);
		lim.fill = GridBagConstraints.HORIZONTAL;
		lim.anchor = GridBagConstraints.CENTER;
		layout.setConstraints(c1, lim);
		this.add(c1);

		this.panelSouth.setLayout(null);
		this.setVisible(false);
	}
	
	public void addTableRow(Integer num,  Pair<String, Pair<String, String>> price) {
		model.addRow(new Object[]{num, price.getY().getX(), price.getY().getY(), price.getX()} );
		this.count++;
	}
	
	public void deleteOp(Integer i){
		model.removeRow(i-1);
	}
	
	public void deleteTable() {
		for(int i=this.count-1; i>=0; i--) {
			model.removeRow(i);
		}
		this.count=0;
	}
	
	public void addLabelPrice(String price){
		this.labPrice.setText(price);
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

	@Override
	public JButton getBtnDeleteCart() {
		return this.btnEmptyCart;
	}

	@Override
	public JButton getBtnDeleteOperation() {
		return this.btnDeleteOp;
	}

	@Override
	public String getOperationDelete() {
		return this.text.getText();
	}

	@Override
	public JTextField getOp() {
		return this.text;
	}

}

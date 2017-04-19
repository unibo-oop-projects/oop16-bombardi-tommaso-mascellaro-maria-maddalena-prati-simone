package view.panels;


import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import controller.ControllerImpl;
import controller.interfaces.Controller;
import model.admin.Pair;
import view.panels.interfaces.PanelTable;

public class PanelTableImpl extends JPanel implements PanelTable {

	private static final long serialVersionUID = 1L;
	private final Controller ci;
	private JTable table;
	
	//private final Controller ci = new ControllerImpl();

	public PanelTableImpl(){
		this.ci  = new ControllerImpl();
		
		Object[] columnHeaders = {"Op. Numero", "Username", "Tipo operaz.", 
				"Dettaglio operaz.", "Incasso Op. €", "Guadagno op. €"};
		

		Object[][] rowData= {};
		for (int i = 0; i<ci.getAllOperations().size(); i++){
			for(Pair<Integer, String> op : ci.getAllOperations()) {
				Object[][] data = {{op.getX(), op.getY(), ci.getOperationDescription(op),
	    			ci.getOperationDetails(op), ci.getOperationGain(op).getX(), ci.getOperationGain(op).getY()}};
				
				rowData= data;
			}
			
		}
	
		
		
/*

        Object[][] rowData = {
        	 {"", "", "", "", "", ""},

             { "Marco", "Rossi", new Integer(34), new Boolean(true), "", "" },

             { "Mauro", "Bianchi", new Integer(32), new Boolean(false), "", "" },
             {"Antonio", "Tancredi", new Integer(22), new Boolean(true), "", ""}

         };
        		
        	/*for(Pair<Integer, String> op : ci.getAllOperations()) {
        		{op.getX(), op.getY(), ci.getOperationDescription(op),
        			ci.getOperationDetails(op), ci.getOperationGain(op).getX(), ci.getOperationGain(op).getY()}
        	}*/

		//DefaultTableModel model = new DefaultTableModel();
		//table.setModel(model);
       
		
		this.table = new JTable(rowData, columnHeaders);
        this.table.setBounds(0, 0, FrameSize.WIDTH.getValue(), FrameSize.HEIGHT.getValue()/25);
        this.table.setEnabled(false);
        
        this.add(table);
        this.table.setFillsViewportHeight(true);
        JScrollPane scrollpane = new JScrollPane(table);
       // this.scrollpane.setBounds(0, 0, FrameSize.WIDTH.getValue(), FrameSize.HEIGHT.getValue()/25);
        this.add(scrollpane);
        
        this.setVisible(false);
        //this.setLayout(null);
	}

	@Override
	public JPanel getPanelTable() {
		return this;
	}
	
}

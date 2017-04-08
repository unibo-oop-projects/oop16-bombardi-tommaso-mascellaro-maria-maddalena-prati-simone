package view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.swing.JFrame;

import view.panels.PanelBaseImpl;
import view.panels.interfaces.PanelBase;


public class SkiCenterGUI extends JFrame  {
	private static final long serialVersionUID = 1L;
	private final PanelBase panelsBasicObj = new PanelBaseImpl();
	 
	public SkiCenterGUI() throws IOException {
		
		panelsBasicObj.getPanelBase().add(panelsBasicObj.getPanelWelcome());
		
		panelsBasicObj.getUserPanel().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				// TODO Auto-generated method stub
				panelsBasicObj.getPanelWelcome().setVisible(false);
				panelsBasicObj.getPanelBase().add(panelsBasicObj.getPanelUser());
				panelsBasicObj.getPanelUser().setVisible(true);
			}
		});
		
       panelsBasicObj.getAdminPanel().addActionListener(new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			panelsBasicObj.getPanelWelcome().setVisible(false);
			panelsBasicObj.getPanelBase().add(panelsBasicObj.getPanelAdmin());
			panelsBasicObj.getPanelAdmin().setVisible(true);
		}
	});
		
        
        this.setLocationRelativeTo(null);
        this.setTitle("SKICENTER");
        //this.setResizable(true);
        this.setSize(500, 500);
		//this.pack();
        this.setLocationByPlatform(true);
        this.getContentPane().add(panelsBasicObj.getPanelBase());
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setVisible(true);

		
	}
	
	
	
	
	public static void main(final String[] args) throws IOException {
        new SkiCenterGUI();
    } 
}



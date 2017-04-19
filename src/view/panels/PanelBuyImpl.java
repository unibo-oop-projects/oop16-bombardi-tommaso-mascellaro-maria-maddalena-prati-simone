package view.panels;

import java.awt.Color;
import java.awt.Image;
import java.util.HashMap;
import java.util.Map;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import controller.ControllerImpl;
import controller.interfaces.Controller;
import model.admin.Object1;
import view.panels.interfaces.PanelBuy;


public class PanelBuyImpl extends JPanel implements PanelBuy {
	private static final long serialVersionUID = 1L;
	private final Controller ci;
	
	private final JButton btnRetMenu;
	
	private Map<JButton, Object1> jbMap;
	
	private final Color bluette;
		
    public PanelBuyImpl() {
    	
    	this.ci = new ControllerImpl();
    	this.jbMap = new HashMap<>();
    	
    	
    	int countCol = 0;
    	int countRig = 0;
    	for(Object1 obj : ci.getBuyObjects()) {
    		ImageIcon icon = new ImageIcon(obj.getObjectImage());
    		JButton bt = new JButton(icon);
    		JLabel jl = new JLabel (obj.getObjectDescription());
    		Image scaledImage = icon.getImage().getScaledInstance(FrameSize.WIDTH.getValue()/7,(int)(FrameSize.HEIGHT.getValue()/5), Image.SCALE_DEFAULT);
    		icon.setImage(scaledImage);
    		bt.setBounds(15+(FrameSize.WIDTH.getValue()/4*countCol), 15+(FrameSize.HEIGHT.getValue()/4*countRig), FrameSize.WIDTH.getValue()/7, FrameSize.HEIGHT.getValue()/5);
    		jl.setBounds(15+(FrameSize.WIDTH.getValue()/4*countCol), 125+(int)((FrameSize.HEIGHT.getValue()/4*countRig)), FrameSize.WIDTH.getValue()/7, FrameSize.HEIGHT.getValue()/40);
    		this.jbMap.put(bt, obj);
    		this.add(bt);
    		this.add(jl);
    		countCol++;
    		if(countCol==4) {
    			countCol=0;
    			countRig++;
    		}
    	}
    	
    	this.btnRetMenu = new JButton("Pagina precedente");
		this.btnRetMenu.setBounds((int)(FrameSize.WIDTH.getValue()/1.5), (int)(FrameSize.HEIGHT.getValue()/1.25), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/10);
		this.add(btnRetMenu);
		this.btnRetMenu.setContentAreaFilled(false);
		this.btnRetMenu.setBorderPainted(false);
	
		this.bluette = new Color (171, 205, 239);
		this.setBackground(bluette);
		this.setLayout(null);
		this.setVisible(false);
    }
    
	@Override
	public JPanel getPanelBuy() {
		return this;
	}


	@Override
	public JButton getBtnRetMenu() {
		return this.btnRetMenu;
	}
}

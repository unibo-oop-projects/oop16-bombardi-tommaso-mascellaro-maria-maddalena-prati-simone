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
import model.admin.enums.Object1;
import view.panels.interfaces.PanelBuy;


public class PanelBuyImpl extends JPanel implements PanelBuy {
	private static final long serialVersionUID = 1L;
	private final Controller ci;
	
	private final JButton btnRetMenu;
	private final JButton btnCart;
	
	private Map<JButton, Object1> jbMap;
	
	private final Color bluette;
	private final ImageIcon imgCart;
		
    public PanelBuyImpl() {
    	
    	this.ci = new ControllerImpl();
    	this.jbMap = new HashMap<>();
    		
    	int countCol = 0;
    	int countRig = 0;
    	for(Object1 obj : ci.getBuyObjects()) {
    		ImageIcon icon = new ImageIcon(getClass().getResource(obj.getObjectImage()));
    		JButton bt = new JButton(icon);
    		JLabel jl = new JLabel (obj.getObjectDescription());
    		Image scaledImage = icon.getImage().getScaledInstance(FrameSize.WIDTH.getValue()/7,(int)(FrameSize.HEIGHT.getValue()/5), Image.SCALE_DEFAULT);
    		icon.setImage(scaledImage);
    		bt.setBounds(FrameSize.HEIGHT.getValue()/20+(FrameSize.WIDTH.getValue()/4*countCol), FrameSize.HEIGHT.getValue()/25+(FrameSize.HEIGHT.getValue()/4*countRig), FrameSize.WIDTH.getValue()/7, FrameSize.HEIGHT.getValue()/5);
    		jl.setBounds(FrameSize.HEIGHT.getValue()/20+(FrameSize.WIDTH.getValue()/4*countCol), FrameSize.HEIGHT.getValue()/4+(int)((FrameSize.HEIGHT.getValue()/4*countRig)), FrameSize.WIDTH.getValue()/7, FrameSize.HEIGHT.getValue()/40);
    		this.jbMap.put(bt, obj);
    		this.add(bt);
    		this.add(jl);
    		countCol++;
    		if(countCol==4) {
    			countCol=0;
    			countRig++;
    		}
    	}
    	
    	imgCart = new ImageIcon(getClass().getResource("/pictures/carrello.gif"));
    	this.btnCart = new JButton(imgCart);
		Image scaledImage = imgCart.getImage().getScaledInstance(FrameSize.WIDTH.getValue()/12,(int)(FrameSize.HEIGHT.getValue()/10), Image.SCALE_DEFAULT);
		
		imgCart.setImage(scaledImage);	
		this.btnCart.setBounds((int)(FrameSize.WIDTH.getValue()/1.2), (int)(FrameSize.HEIGHT.getValue()/1.25), (int)(FrameSize.WIDTH.getValue()/12), FrameSize.HEIGHT.getValue()/10);
    	this.add(btnCart);
    	
    	this.btnRetMenu = new JButton("Pagina precedente");
		this.btnRetMenu.setBounds((int)(FrameSize.WIDTH.getValue()/1.8), (int)(FrameSize.HEIGHT.getValue()/1.25), FrameSize.WIDTH.getValue()/4, FrameSize.HEIGHT.getValue()/10);
		this.add(btnRetMenu);
	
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

	@Override
	public JButton getBtnCart() {
		return this.btnCart;
	}

	@Override
	public Map<JButton, Object1> getBtnObj() {
		return this.jbMap;
	}

	
}

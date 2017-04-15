package view.panels;

import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

import view.panels.interfaces.PanelBuy;


public class PanelBuyImpl extends JPanel implements PanelBuy {
	private static final long serialVersionUID = 1L;
	private final JButton btnRetMenu;
	/*private final JButton btnJacket;
	private final JButton btnSki;
	private final JButton btnSnow;
	private final JButton btnGloves;
	private final JButton btnScarf;*/
	private List<JButton> jbList;
	

	private ImageIcon icon;
	//private JLabel label;
	
    public PanelBuyImpl() {
    	
    	
    	
    	icon = new ImageIcon("background/sfondo.jpeg");
    	this.jbList = new ArrayList <>();
    	
    	/*this.btnGloves = new JButton(icon);
    	this.btnGloves.setBounds(10, 10, 100, 100);
    	this.add(btnGloves);
    	
    	this.btnJacket = new JButton(icon);
    	this.btnJacket.setBounds(130, 10, 100, 100);
    	this.add(btnJacket);
    	
    	this.btnScarf = new JButton(icon);
    	this.btnScarf.setBounds(250, 10, 100, 100);
    	this.add(btnScarf);
    	
    	this.btnSki = new JButton(icon);
    	this.btnSki.setBounds(370, 10, 100, 100);
    	this.add(btnSki);
    	
    	this.btnSnow = new JButton(icon);
    	this.btnSnow.setBounds(10, 150, 100, 100);
    	this.add(btnSnow);*/
    	//label = new JLabel(icon);
    	int a=10, b=10;
    	for (int i=1;i<=3;i++) {
    		a=10;
    		for (int j=1;j<=4;j++) {
        		JButton bt = new JButton(icon);
        		bt.setBounds(a, b, 100, 100);
        		this.jbList.add(bt);
        		this.add(bt);
        		a=a+110;
    		}
    		b=b+130;
    	}


    	this.btnRetMenu = new JButton("Torna al Menù");
		this.btnRetMenu.setBounds(300, 400, 150, 50);
		this.add(btnRetMenu);
	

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

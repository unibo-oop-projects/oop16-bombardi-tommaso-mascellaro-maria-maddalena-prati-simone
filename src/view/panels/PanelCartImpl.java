package view.panels;

import java.awt.Color;

import javax.swing.JButton;
import javax.swing.JPanel;

import view.panels.interfaces.PanelCart;

public class PanelCartImpl extends JPanel implements PanelCart {

	private static final long serialVersionUID = 1L;

	private final JButton btnRetMenu;
	private final Color bluette;
	
	public PanelCartImpl(){
		
		
		
		this.btnRetMenu = new JButton("Pagina precedente");
		this.btnRetMenu.setBounds((int)(FrameSize.WIDTH.getValue()/1.8), (int)(FrameSize.HEIGHT.getValue()/1.3), (int)(FrameSize.WIDTH.getValue()/4.5), FrameSize.HEIGHT.getValue()/10);
		this.add(btnRetMenu);
		
		this.bluette = new Color (171, 205, 239);
		this.setBackground(bluette);
		
		this.setLayout(null);
		this.setVisible(false);
	}

	@Override
	public JPanel getPanelCart() {
		return this;
	}

	@Override
	public JButton getBtnRetMenu() {
		return this.btnRetMenu;
	}

}

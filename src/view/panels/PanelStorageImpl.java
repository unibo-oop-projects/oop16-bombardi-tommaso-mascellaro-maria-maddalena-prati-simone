package view.panels;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.util.HashMap;
import java.util.Map;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import controller.ControllerImpl;
import controller.interfaces.Controller;
import model.admin.enums.Object2;
import view.panels.interfaces.PanelStorage;
/**
 * 
 * panel storage class.
 *
 */
public class PanelStorageImpl extends JPanel implements PanelStorage {

    private static final long serialVersionUID = 1L;
    private final JButton btnRetMenu;
    private final JButton btnCart;
    private final Map<JButton, Object2> jbMap;
    private static final int C1 = 171;
    private static final int C2 = 205;
    private static final int C3 = 239;
    /**
     * panel storage constructor.
     */
    public PanelStorageImpl() {
        super();
        final Controller ci = new ControllerImpl();
        this.jbMap = new HashMap<>();
        int countCol = 0;
        int countRig = 0;
        final JLabel title = new JLabel("Scegli il prodotto che vuoi depositare");
        title.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C22.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C26.getDimension()), (int) (FrameSize.WIDTH.getValue()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        title.setFont(new Font("Tahoma", Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB2.getDimension())));
        this.add(title);
        for (final Object2 obj : ci.getRentAndStorageObjects()) {
            final ImageIcon icon = new ImageIcon(getClass().getResource(obj.getObjectImage()));
            final JButton bt = new JButton(icon);
            final JLabel jl = new JLabel(obj.getObjectDescription());
            final Image scaledImage = icon.getImage().getScaledInstance((int) (FrameSize.WIDTH.getValue() / Dimension.W_C17.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C18.getDimension()), Image.SCALE_DEFAULT);
            icon.setImage(scaledImage);
            bt.setBounds((int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()) + (FrameSize.WIDTH.getValue() / 4 * countCol), (int) (FrameSize.HEIGHT.getValue() / Dimension.W_C18.getDimension()) + (int) ((FrameSize.HEIGHT.getValue() / Dimension.H_C14.getDimension() * countRig)), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C17.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C18.getDimension()));
            jl.setBounds((int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()) + (FrameSize.WIDTH.getValue() / 4 * countCol), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C10.getDimension()) + (int) ((FrameSize.HEIGHT.getValue() / Dimension.H_C14.getDimension() * countRig)), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C17.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C26.getDimension()));
            this.jbMap.put(bt, obj);
            this.add(bt);
            this.add(jl);
            countCol++;
            if (countCol == 4) {
                countCol = 0;
                countRig++;
            }
        }
        this.btnRetMenu = new JButton("Pagina precedente");
        this.btnRetMenu.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C6.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C0.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        this.add(btnRetMenu);
        final ImageIcon imgCart = new ImageIcon(getClass().getResource("/pictures/carrello.gif"));
        this.btnCart = new JButton(imgCart);
        final Image scaledImage = imgCart.getImage().getScaledInstance((int) (FrameSize.WIDTH.getValue() / Dimension.W_C19.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()), Image.SCALE_DEFAULT);
        imgCart.setImage(scaledImage);
        this.btnCart.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C1.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C0.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C19.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        this.add(btnCart);
        final Color bluette = new Color(C1, C2, C3);
        this.setBackground(bluette);
        this.setLayout(null);
        this.setVisible(false);
    }
    @Override
    public JPanel getPanelStorage() {
        return this;
    }
    @Override
    public JButton getBtnReturnMenu() {
        return this.btnRetMenu;
    }
    @Override
    public JButton getBtnCart() {
        return this.btnCart;
    }
    @Override
    public Map<JButton, Object2> getBtnObj() {
        return this.jbMap;
    }
}

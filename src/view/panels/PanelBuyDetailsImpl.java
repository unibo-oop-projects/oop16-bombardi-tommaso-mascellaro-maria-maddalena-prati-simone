package view.panels;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.util.Optional;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import model.admin.enums.Object1;
import view.panels.interfaces.PanelBuyDetails;
/**
 * 
 * class for panel buy with details.
 *
 */
public class PanelBuyDetailsImpl extends JPanel implements PanelBuyDetails {
    private static final long serialVersionUID = 1L;
    private final JButton btnPrice;
    private final JButton btnRetMenu;
    private final JButton btnAddCart;
    private final JButton btnCart;
    private JLabel labImg;
    private JLabel labSize;
    private JLabel labQuantity;
    private JLabel labTitle;
    private JLabel labPrice;
    private JComboBox<String> comboSize;
    private JTextField quantity;
    private final String[] size = new String[] {"Small", "Medium", "Large"};
    private Optional<Object1> obj;

    //COLORE
    private static final int C1 = 171;
    private static final int C2 = 205;
    private static final int C3 = 239;

    /**
     * panel buy details constructor.
     */
    public PanelBuyDetailsImpl() {
        super();
        this.obj = Optional.empty();
        //BOTTONE AGGIUNGI AL CARRELLO
        this.btnAddCart = new JButton("Aggiungi al carrello");
        this.btnAddCart.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C21.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C1.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C14.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        this.add(btnAddCart);
        //BOTTONE CALCOLA PREZZO
        this.btnPrice = new JButton("Calcola Prezzo");
        this.btnPrice.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C11.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C1.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C14.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        this.add(btnPrice);
        //BOTTONE TORNA AL MENU
        this.btnRetMenu = new JButton("Pagina precedente");
        this.btnRetMenu.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C6.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C1.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C14.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        this.add(btnRetMenu);
        //BOTTONE CARRELLO
        final ImageIcon imgCart = new ImageIcon(getClass().getResource("/pictures/carrello.gif"));
        this.btnCart = new JButton(imgCart);
        final Image scaledImage = imgCart.getImage().getScaledInstance((int) (FrameSize.WIDTH.getValue() / Dimension.W_C19.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()), Image.SCALE_DEFAULT);
        imgCart.setImage(scaledImage);
        this.btnCart.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C1.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C1.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C19.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        this.add(btnCart);
        //COLORE SFONDO
        final Color bluette = new Color(C1, C2, C3);
        this.setBackground(bluette);
        this.setLayout(null);
        this.setVisible(false);
    }
    @Override
    public void addDetails() {
        //AGGIUNTA IMMAGINE
        final ImageIcon img = new ImageIcon(getClass().getResource(obj.get().getObjectImage()));
        final Image scaledImage = img.getImage().getScaledInstance(FrameSize.WIDTH.getValue() / 3, FrameSize.HEIGHT.getValue() / 2, Image.SCALE_DEFAULT);
        img.setImage(scaledImage);
        this.labImg = new JLabel(img);
        this.labImg.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C20.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C22.getDimension()), (int) (FrameSize.WIDTH.getValue() / 3), FrameSize.HEIGHT.getValue() / 2);
        this.add(labImg);
        //LABEL TITOLO
        this.labTitle = new JLabel(obj.get().getObjectDescription());
        this.labTitle.setBounds((int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()), FrameSize.WIDTH.getValue() / 2, (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C22.getDimension()));
        this.labTitle.setFont(new Font("Tahoma", Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB.getDimension())));
        this.labTitle.setForeground(Color.RED);
        this.add(labTitle);
        //TAGLIE
        this.labSize = new JLabel("Seleziona la taglia");
        this.labSize.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C7.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C18.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(labSize);
        this.comboSize = new JComboBox<String>(size);
        this.comboSize.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C3.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C18.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(comboSize);
        //QUANTITA' con label e textfield
        this.labQuantity = new JLabel("Numero di articoli (1-10)");
        this.labQuantity.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C7.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C13.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(labQuantity);
        this.quantity = new JTextField("1");
        this.quantity.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C3.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C13.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(quantity);
        //LABEL PREZZO
        this.labPrice = new JLabel();
        this.labPrice.setBounds((int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C7.getDimension()), (int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.labPrice.setFont(new Font("Tahoma", Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB2.getDimension())));
        this.add(labPrice);
    }
    @Override
    public void removeDetails() {
        this.remove(labImg);
        this.remove(comboSize);
        this.remove(labTitle);
        this.remove(labSize);
        this.remove(labQuantity);
        this.remove(quantity);
        this.remove(labPrice);
    }
    @Override
    public void setObject(final Object1 ob) {
        this.obj = Optional.of(ob);
    }
    @Override
    public void resetObject() {
        this.obj = Optional.empty();
    }
    @Override
    public void setPriceLabel(final String s) {
        this.labPrice.setText("Prezzo = " + s + " Euro");
    }
    @Override
    public void removeLabel() {
        this.labPrice.setText("");
    }
    @Override
    public JPanel getPanelBuyDetails() {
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
    public JButton getBtnAddCart() {
        return this.btnAddCart;
    }
    @Override
    public JButton getPrice() {
        return this.btnPrice;
    }
    @Override
    public Optional<Object1> getObj() {
        return this.obj;
    }
    @Override
    public JTextField getTextNum() {
        return this.quantity;
    }
    @Override
    public JComboBox<String> getComboSize() {
        return this.comboSize;
    }
}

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

import controller.ControllerImpl;
import controller.interfaces.Controller;
import model.admin.enums.Object2;
import model.admin.enums.Season;
import view.panels.interfaces.PanelRentDetails;
/**
 * 
 * classe panel rent details.
 *
 */
public class PanelRentDetailsImpl extends JPanel implements PanelRentDetails {

    private static final long serialVersionUID = 1L;
    private final transient Controller ci;
    private final JButton btnPrice;
    private final JButton btnRetMenu;
    private final JButton btnAddCart;
    private final JButton btnCart;
    private JLabel labImg;
    private JLabel labSize;
    private JLabel labQuantity;
    private JLabel labTitle;
    private JLabel labPrice;
    private JLabel labSeason;
    private JComboBox<String> comboSeason;
    private JLabel labDays;
    private JTextField days;
    private JComboBox<String> comboSize;
    private JTextField quantity;
    private final String[] size = new String[] {"Small", "Medium", "Large"};
    private transient Optional<Object2> obj;
    private static final int C1 = 171;
    private static final int C2 = 205;
    private static final int C3 = 239;

    /**
     * panel rent constructor.
     */
    public PanelRentDetailsImpl() {
        super();
        this.ci = new ControllerImpl();
        this.obj = Optional.empty();
        //BOTTONE AGGIUNGI AL CARRELLO
        this.btnAddCart = new JButton("Aggiungi al carrello");
        this.btnAddCart.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C21.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C1.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C14.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        this.add(btnAddCart);
        //BOTTONE PREZZO
        this.btnPrice = new JButton("Calcola Prezzo");
        this.btnPrice.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C11.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C1.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C14.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        this.add(btnPrice);
        //BOTTONE MENU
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
        final Color bluette = new Color(C1, C2, C3);
        this.setBackground(bluette);
        this.setLayout(null);
        this.setVisible(false);

    }
    @Override
    public void addDetails() {
        final ImageIcon img = new ImageIcon(getClass().getResource(obj.get().getObjectImage()));
        final Image scaledImage = img.getImage().getScaledInstance(FrameSize.WIDTH.getValue() / 3, FrameSize.HEIGHT.getValue() / 2, Image.SCALE_DEFAULT);
        img.setImage(scaledImage);
        this.labImg = new JLabel(img);
        this.labImg.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C20.getDimension()), (int) (FrameSize.HEIGHT.getValue() /  Dimension.H_C22.getDimension()), (int) (FrameSize.WIDTH.getValue() / 3), FrameSize.HEIGHT.getValue() / 2);
        this.add(labImg);
        this.labTitle = new JLabel(obj.get().getObjectDescription());
        this.labTitle.setBounds((int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() /  Dimension.H_C22.getDimension()), FrameSize.WIDTH.getValue() / 2, (int) (FrameSize.HEIGHT.getValue() /  Dimension.H_C22.getDimension()));
        this.labTitle.setFont(new Font("Tahoma", Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB.getDimension())));
        this.labTitle.setForeground(Color.RED);
        this.add(labTitle);
        this.labSize = new JLabel("Seleziona la taglia");
        this.labSize.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C7.getDimension()), (int) (FrameSize.HEIGHT.getValue() /  Dimension.H_C18.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(labSize);
        this.comboSize = new JComboBox<String>(size);
        this.comboSize.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C3.getDimension()), (int) (FrameSize.HEIGHT.getValue() /  Dimension.H_C18.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(comboSize);
        this.labSeason = new JLabel("Seleziona il periodo");
        this.labSeason.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C7.getDimension()), (int) (FrameSize.HEIGHT.getValue() /  Dimension.H_C16.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(labSeason);
        this.comboSeason = new JComboBox<String>();
        for (final Season elem : ci.getSeasons()) {
            this.comboSeason.addItem(elem.getSeasonDetail());
        }
        this.comboSeason.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C3.getDimension()), (int) (FrameSize.HEIGHT.getValue() /  Dimension.H_C16.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(comboSeason);
        this.labQuantity = new JLabel("Numero di articoli (1-10)");
        this.labQuantity.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C7.getDimension()), (int) (FrameSize.HEIGHT.getValue() /  Dimension.H_C13.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(labQuantity);
        this.quantity = new JTextField("1");
        this.quantity.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C3.getDimension()), (int) (FrameSize.HEIGHT.getValue() /  Dimension.H_C13.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(quantity);
        this.labDays = new JLabel("Inserisci la durata (1-20)");
        this.labDays.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C7.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.W_C8.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(labDays);
        this.days = new JTextField("1");
        this.days.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C3.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.W_C8.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(days);
        this.labPrice = new JLabel();
        this.labPrice.setBounds((int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C7.getDimension()), FrameSize.WIDTH.getValue() / 2, (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.labPrice.setFont(new Font("Tahoma", Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB3.getDimension())));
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
        this.remove(labDays);
        this.remove(comboSeason);
        this.remove(labSeason);
        this.remove(days);
    }
    @Override
    public void setObject(final Object2 ob) {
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
    public void removePriceLabel() {
        this.labPrice.setText("");
    }
    @Override
    public JPanel getPanelRentDetails() {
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
    public Optional<Object2> getObj() {
        return this.obj;
    }
    @Override
    public String getSeason() {
        return this.comboSeason.getSelectedItem().toString();
    }
    @Override
    public JTextField getTextDays() {
        return this.days;
    }
    @Override
    public JTextField getTextNum() {
        return this.quantity;
    }
    @Override
    public JComboBox<String> getComboSeason() {
        return this.comboSeason;
    }
    @Override
    public JComboBox<String> getComboSize() {
        return this.comboSize;
    }
}

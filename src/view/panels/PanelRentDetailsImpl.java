package view.panels;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.util.Optional;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import controller.Controller;
import model.admin.products.Object2;
import model.admin.products.Season;
import view.panels.interfaces.PanelRentDetails;
/**
 * 
 * class panel rent details.
 *
 */
public class PanelRentDetailsImpl extends JPanel implements PanelRentDetails {

    private static final long serialVersionUID = 1L;
    private final transient Controller ci;
    private final JButton btnRetMenu;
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

    private void resetComp() {
        this.days.setText("1");
        this.quantity.setText("1");
        this.comboSeason.setSelectedIndex(0);
        this.comboSize.setSelectedIndex(0);
        this.labPrice.setText("");
    }
    private void setPriceLabel(final String s) {
        this.labPrice.setText("Prezzo = " + s + " Euro");
    }
    /**
     * panel rent constructor.
     */
    public PanelRentDetailsImpl() {
        super();
        this.ci = Controller.getController();
        this.obj = Optional.empty();
        //BOTTONE AGGIUNGI AL CARRELLO
        final JButton btnAddCart = new JButton("Aggiungi al carrello");
        btnAddCart.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C21.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C1.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C14.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        this.add(btnAddCart);
        btnAddCart.addActionListener(e-> {
            try {
                ci.addRentObject(this.obj.get(), this.quantity.getText(), this.days.getText(), ci.getSeason(this.comboSeason.getSelectedItem().toString()).get());
                JOptionPane.showMessageDialog(null, "Prodotto aggiunto al carrello");
            } catch (IllegalArgumentException exc) {
                JOptionPane.showMessageDialog(null, "Il numero di oggetti deve essere compreso tra 1 e 10 e il numero di giorni tra 1 e 20");
            }
            resetComp();
        });
        //BOTTONE PREZZO
        final JButton btnPrice = new JButton("Calcola Prezzo");
        btnPrice.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C11.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C1.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C14.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        this.add(btnPrice);
        btnPrice.addActionListener(e-> {
            try {
                setPriceLabel(ci.getRentPrice(this.obj.get(), this.quantity.getText(), this.days.getText(), ci.getSeason(this.comboSeason.getSelectedItem().toString()).get()));
            } catch (IllegalArgumentException exc) {
                JOptionPane.showMessageDialog(null, "Il numero di oggetti deve essere compreso tra 1 e 10 e il numero di giorni tra 1 e 20");
                resetComp();
            }
        });
        //BOTTONE MENU
        this.btnRetMenu = new JButton("Pagina precedente");
        this.btnRetMenu.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C6.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C1.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C14.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        this.add(btnRetMenu);
        //BOTTONE CARRELLO
        final ImageIcon imgCart = new ImageIcon(getClass().getResource("/carrello.gif"));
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
        final ImageIcon img = new ImageIcon(getClass().getResource(obj.get().getImage()));
        final Image scaledImage = img.getImage().getScaledInstance(FrameSize.WIDTH.getValue() / 3, FrameSize.HEIGHT.getValue() / 2, Image.SCALE_DEFAULT);
        img.setImage(scaledImage);
        this.labImg = new JLabel(img);
        this.labImg.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C20.getDimension()), (int) (FrameSize.HEIGHT.getValue() /  Dimension.H_C22.getDimension()), (int) (FrameSize.WIDTH.getValue() / 3), FrameSize.HEIGHT.getValue() / 2);
        this.add(labImg);
        //TITOLO
        this.labTitle = new JLabel(obj.get().getDescription());
        this.labTitle.setBounds((int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() /  Dimension.H_C22.getDimension()), FrameSize.WIDTH.getValue() / 2, (int) (FrameSize.HEIGHT.getValue() /  Dimension.H_C22.getDimension()));
        this.labTitle.setFont(new Font("Tahoma", Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB.getDimension())));
        this.labTitle.setForeground(Color.RED);
        this.add(labTitle);
        //TAGLIA
        this.labSize = new JLabel("Seleziona la taglia");
        this.labSize.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C7.getDimension()), (int) (FrameSize.HEIGHT.getValue() /  Dimension.H_C18.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(labSize);
        this.comboSize = new JComboBox<String>(size);
        this.comboSize.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C3.getDimension()), (int) (FrameSize.HEIGHT.getValue() /  Dimension.H_C18.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(comboSize);
        //STAGIONE
        this.labSeason = new JLabel("Seleziona il periodo");
        this.labSeason.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C7.getDimension()), (int) (FrameSize.HEIGHT.getValue() /  Dimension.H_C16.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(labSeason);
        this.comboSeason = new JComboBox<String>();
        for (final Season elem : ci.getSeasons()) {
            this.comboSeason.addItem(elem.getPeriod());
        }
        this.comboSeason.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C3.getDimension()), (int) (FrameSize.HEIGHT.getValue() /  Dimension.H_C16.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(comboSeason);
        //QUANTITA'
        this.labQuantity = new JLabel("Numero di articoli (1-10)");
        this.labQuantity.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C7.getDimension()), (int) (FrameSize.HEIGHT.getValue() /  Dimension.H_C13.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(labQuantity);
        this.quantity = new JTextField("1");
        this.quantity.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C3.getDimension()), (int) (FrameSize.HEIGHT.getValue() /  Dimension.H_C13.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(quantity);
        //DURATA
        this.labDays = new JLabel("Inserisci la durata (1-20)");
        this.labDays.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C7.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.W_C8.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(labDays);
        this.days = new JTextField("1");
        this.days.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C3.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.W_C8.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(days);
        //PREZZO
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
}

package view.panels;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import controller.ControllerImpl;
import controller.interfaces.Controller;
import model.admin.enums.Season;
import model.admin.enums.Skipass;
import view.panels.interfaces.PanelSkipass;
/**
 * 
 * panel skipass class.
 *
 */
public class PanelSkipassImpl extends JPanel implements PanelSkipass {

    private static final long serialVersionUID = 1L;
    private final JLabel labPrice;
    private final JComboBox<String> listDays;
    private final JComboBox<String> listSeason;
    private final JTextField quantity;
    private final JButton btnRetMenu;
    private final JButton btnAddCart;
    private final JButton btnCart;
    //COLORE
    private static final int C1 = 171;
    private static final int C2 = 205;
    private static final int C3 = 239;

    /**
     * panel skipass constructor.
     */
    public PanelSkipassImpl() {
        super();
        final Controller ci = new ControllerImpl();
        final JLabel title = new JLabel("Acquista lo skipass per la tua vacanza");
        title.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C18.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C3.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        title.setFont(new Font("Tahoma", Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB1.getDimension())));
        this.add(title);
        //GIORNI
        this.listDays = new JComboBox<String>();
        for (final Skipass elem : ci.getSkipass()) {
            this.listDays.addItem(elem.getDescription());
        }
        this.listSeason = new JComboBox<String>();
        for (final Season elem : ci.getSeasons()) {
            this.listSeason.addItem(elem.getPeriod());
        }
        final JLabel days = new JLabel("Scegli la durata");
        days.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C16.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C18.getDimension()), FrameSize.WIDTH.getValue() / 4, (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        add(days);
        //STAGIONE
        final JLabel season = new JLabel("Scegli il periodo");
        season.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C16.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C13.getDimension()), FrameSize.WIDTH.getValue() / 4, (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(season);
        this.listDays.setBounds((int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C18.getDimension()), FrameSize.WIDTH.getValue() / 4, (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(listDays);
        this.listSeason.setBounds((int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C13.getDimension()), FrameSize.WIDTH.getValue() / 4, (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(listSeason);
        final JLabel number = new JLabel("Numero di skipass (1-10)");
        number.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C16.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C8.getDimension()), FrameSize.WIDTH.getValue() / 4, (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(number);
        this.quantity = new JTextField("1");
        this.quantity.setBounds((int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C8.getDimension()), FrameSize.WIDTH.getValue() / 4, (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(quantity);
        this.labPrice = new JLabel();
        this.labPrice.setBounds((int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C7.getDimension()), FrameSize.WIDTH.getValue() / 2, (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        this.labPrice.setFont(new Font("Tahoma", Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB1.getDimension())));
        this.add(labPrice);
        this.btnAddCart = new JButton("Aggiungi al carrello");
        this.btnAddCart.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C21.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.W_C2.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C14.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        this.add(btnAddCart);
        final JButton btnPrice = new JButton("Calcola prezzo");
        btnPrice.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C11.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.W_C2.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C14.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        this.add(btnPrice);

        btnPrice.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(final ActionEvent e) {
                boolean exc = false;
                String price = null;
                final String num = quantity.getText();
                final Skipass sk = ci.getSkipass(listDays.getSelectedItem().toString());
                final Season s = ci.getSeason(listSeason.getSelectedItem().toString());
                try {
                    price = ci.getSkipassPrice(sk, num, s);
                } catch (IllegalArgumentException exception) {
                    exc = true;
                    JOptionPane.showMessageDialog(null, "Il numero di skipass deve essere compreso tra 1 e 10");
                    labPrice.setText("");
                    quantity.setText("1");
                    listDays.setSelectedIndex(0);
                    listSeason.setSelectedIndex(0);
                }
                if (!exc) {
                    labPrice.setText(" Prezzo = " + price + " Euro");
                }
            }
        });

        this.btnRetMenu = new JButton("Pagina precedente");
        this.btnRetMenu.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C6.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C1.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C14.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        this.add(btnRetMenu);
        this.btnRetMenu.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(final ActionEvent e) {
                labPrice.setText("");
                listDays.setSelectedIndex(0);
                listSeason.setSelectedIndex(0);
                quantity.setText("1");
            }
        });
        final ImageIcon imgCart = new ImageIcon(getClass().getResource("/pictures/carrello.gif"));
        this.btnCart = new JButton(imgCart);
        final Image scaledImage = imgCart.getImage().getScaledInstance((int) (FrameSize.WIDTH.getValue() / Dimension.W_C19.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()), Image.SCALE_DEFAULT);

        imgCart.setImage(scaledImage);
        this.btnCart.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C1.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C1.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C19.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        this.add(btnCart);
        this.btnCart.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent arg0) {
                labPrice.setText("");
                listDays.setSelectedIndex(0);
                listSeason.setSelectedIndex(0);
                quantity.setText("1");
            }
        });
        final Color bluette = new Color(C1, C2, C3);
        this.setBackground(bluette);
        this.setLayout(null);
        this.setVisible(false);
    }
    @Override
    public void removeLabel() {
        this.labPrice.setText("");
    }
    @Override
    public JPanel getPanelSkipass() {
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
    public JButton getBtnAddCart() {
        return this.btnAddCart;
    }
    @Override
    public String getDay() {
        return this.listDays.getSelectedItem().toString();
    }
    @Override
    public String getSeason() {
        return this.listSeason.getSelectedItem().toString();
    }
    @Override
    public JTextField getTextNum() {
        return this.quantity;
    }
    @Override
    public JComboBox<String> getComboDays() {
        return this.listDays;
    }
    @Override
    public JComboBox<String> getComboSeason() {
        return this.listSeason;
    }
    

}

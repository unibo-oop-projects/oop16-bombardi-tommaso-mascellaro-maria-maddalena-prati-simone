package view.panels;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import controller.Controller;
import model.admin.products.Instructor;
import model.admin.products.Season;
import view.panels.interfaces.PanelInstructor;
/**
 * 
 * panel instructor class. 
 */
public class PanelInstructorImpl extends JPanel implements PanelInstructor {
    private static final long serialVersionUID = 1L;
    private final JLabel labPrice;
    private final JComboBox<String> listHours;
    private final JComboBox<String> listSeason;
    private final JTextField numPerson;
    private final JButton btnRetMenu;
    private final JButton btnCart;
    //COLORE
    private static final int C1 = 171;
    private static final int C2 = 205;
    private static final int C3 = 239;

    private void resetComp() {
        listSeason.setSelectedIndex(0);
        numPerson.setText("1");
        listHours.setSelectedIndex(0);
        labPrice.setText("");
    }

    /**
     * panel instructor constructor.
     */
    public PanelInstructorImpl() {
        super();
        final Controller ci = Controller.getController();
        //TITOLO
        final JLabel title = new JLabel("Scegli il maestro per la tua lezione di sci o snowboard");
        title.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C22.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()), (int) (FrameSize.WIDTH.getValue()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        title.setFont(new Font("Tahoma", Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB1.getDimension())));
        this.add(title);
        //ORARI LEZIONI
        final JLabel hours = new JLabel("Scegli il tipo di lezione");
        hours.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C16.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C18.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(hours);
        this.listHours = new JComboBox<String>();
        for (final Instructor elem : ci.getInstructors()) {
            this.listHours.addItem(elem.getDescription());
        }
        this.listHours.setBounds((int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C18.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(listHours);
        //STAGIONE
        final JLabel season = new JLabel("Scegli il periodo");
        season.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C16.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C13.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(season);
        this.listSeason = new JComboBox<String>();
        for (final Season elem : ci.getSeasons()) {
            this.listSeason.addItem(elem.getPeriod());
        }
        this.listSeason.setBounds((int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C13.getDimension()), FrameSize.WIDTH.getValue() / 4, (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(listSeason);
        //NUMERO PARTECIPANTI
        final JLabel person = new JLabel("Numero di partecipanti (1-4)");
        person.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C16.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C8.getDimension()), FrameSize.WIDTH.getValue() / 4, (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(person);
        this.numPerson = new JTextField("1");
        this.numPerson.setBounds((int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C8.getDimension()), FrameSize.WIDTH.getValue() / 4, (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(numPerson);
        //AGGIUNGI AL CARRELLO
        final JButton btnAddCart = new JButton("Aggiungi al carrello");
        btnAddCart.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C21.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C1.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C14.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        add(btnAddCart);
        btnAddCart.addActionListener(e-> {
            final Instructor ore = ci.getInstructor(this.listHours.getSelectedItem().toString()).get();
            final Season s = ci.getSeason(this.listSeason.getSelectedItem().toString()).get();
            try {
                ci.addInstructor(ore, this.numPerson.getText(), s);
                JOptionPane.showMessageDialog(null, "Lezione aggiunta al carrello");
            } catch (IllegalArgumentException exc) {
                JOptionPane.showMessageDialog(null, "Il numero di allievi deve essere compreso tra 1 e 4");
            }
            resetComp();
        });
        //PREZZO
        this.labPrice = new JLabel();
        this.labPrice.setBounds((int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C7.getDimension()), FrameSize.WIDTH.getValue() / 2, (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        this.labPrice.setFont(new Font("Tahoma", Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB1.getDimension())));
        this.add(labPrice);
        //BOTTONE CALCOLA PREZZO
        final JButton btnPrice = new JButton("Calcola prezzo");
        btnPrice.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C11.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C1.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C14.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        this.add(btnPrice);
        btnPrice.addActionListener(e-> {
                boolean exc = false;
                String price = null;
                final String per = numPerson.getText();
                final Instructor ore = ci.getInstructor(listHours.getSelectedItem().toString()).get();
                final Season s = ci.getSeason(listSeason.getSelectedItem().toString()).get();
                try {
                    price = ci.getInstructorPrice(ore, per, s);
                } catch (IllegalArgumentException exception) {
                    exc = true;
                    JOptionPane.showMessageDialog(null, "Il numero di allievi deve essere compreso tra 1 e 4");
                    resetComp();
                }
                if (!exc) {
                    labPrice.setText(" Prezzo = " + price + " Euro");
                }
        });
        //BOTTONE RITORNA AL MENU
        this.btnRetMenu = new JButton("Pagina precedente");
        this.btnRetMenu.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C6.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C1.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C14.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        this.add(btnRetMenu);
        this.btnRetMenu.addActionListener(e-> {
                resetComp();
        });
        //CARRELLO
        final ImageIcon imgCart = new ImageIcon(getClass().getResource("/carrello.gif"));
        this.btnCart = new JButton(imgCart);
        final Image scaledImage = imgCart.getImage().getScaledInstance((int) (FrameSize.WIDTH.getValue() / Dimension.W_C19.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()), Image.SCALE_DEFAULT);
        imgCart.setImage(scaledImage);
        this.btnCart.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C1.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C1.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C19.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        this.add(btnCart);
        this.btnCart.addActionListener(e-> {
                resetComp();
        });
        //SFONDO
        final Color bluette = new Color(C1, C2, C3);
        this.setBackground(bluette);
        this.setLayout(null);
        this.setVisible(false);
    }
    @Override
    public JPanel getPanelInstructor() {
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

package view.panels;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import view.panels.interfaces.PanelPurchase;
/**
 * 
 * Class of panelPurchase.
 *
 */
public class PanelPurchaseImpl extends JPanel implements PanelPurchase {

    private static final long serialVersionUID = 1L;
    private final JTextField username;
    private final JTextField password;
    private final JTextField name;
    private final JTextField surname;
    private final JTextField username2;
    private final JTextField password2;
    private final JTextField owner;
    private final JTextField card;
    private final JTextField date;
    private final JTextField cvc;
    private final JButton btnLogin;
    private final JButton btnReg;
    private final JButton btnPay;
    private final JButton btnRetMenu;
    private final JLabel labWelcome;
    private static final String MYFONT = "Tahoma";

  //COLORE
    private static final int C1 = 171;
    private static final int C2 = 205;
    private static final int C3 = 239;

    /**
     * Constructor of panelPurchase.
     */
    public PanelPurchaseImpl() {
        super();
        //LAB TITOLO 
        final JLabel labTitle1 = new JLabel("Sei gia' registrato? Accedi");
        labTitle1.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C20.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C28.getDimension()), (int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        labTitle1.setFont(new Font(MYFONT, Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB3.getDimension())));
        labTitle1.setForeground(Color.RED);
        this.add(labTitle1);
        final JLabel labTitle2 = new JLabel("Registrati come nuovo utente");
        labTitle2.setBounds((int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C28.getDimension()), (int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        labTitle2.setFont(new Font(MYFONT, Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB3.getDimension())));
        labTitle2.setForeground(Color.RED);
        this.add(labTitle2);
        //USERNAME
        final JLabel labUser = new JLabel("Username");
        labUser.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C20.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()), (int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        labUser.setFont(new Font(MYFONT, Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB4.getDimension())));
        this.add(labUser);
        this.username = new JTextField();
        this.username.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C15.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(username);
        final JLabel labUser2 = new JLabel("Username");
        labUser2.setBounds((int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()), (int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        labUser2.setFont(new Font(MYFONT, Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB4.getDimension())));
        this.add(labUser2);
        this.username2 = new JTextField();
        this.username2.setBounds((int) (FrameSize.WIDTH.getValue() /  Dimension.W_C3.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C15.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(username2);
        //PASSWORD
        final JLabel labPass = new JLabel("Password");
        labPass.setBounds((int) (FrameSize.WIDTH.getValue() /  Dimension.W_C20.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C20.getDimension()), (int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        labPass.setFont(new Font(MYFONT, Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB4.getDimension())));
        this.add(labPass);
        this.password = new JPasswordField();
        this.password.setBounds((int) (FrameSize.WIDTH.getValue() /  Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C20.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C15.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(password);
        final JLabel labPass2 = new JLabel("Password");
        labPass2.setBounds((int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C20.getDimension()), (int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        labPass2.setFont(new Font(MYFONT, Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB4.getDimension())));
        this.add(labPass2);
        this.password2 = new JPasswordField();
        this.password2.setBounds((int) (FrameSize.WIDTH.getValue() /  Dimension.W_C3.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C20.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C15.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(password2);
        //NOME
        final JLabel labName = new JLabel("Nome");
        labName.setBounds((int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C17.getDimension()), (int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        labName.setFont(new Font(MYFONT, Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB4.getDimension())));
        this.add(labName);
        this.name = new JTextField();
        this.name.setBounds((int) (FrameSize.WIDTH.getValue() /  Dimension.W_C3.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C17.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C15.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(name);
        //COGNOME
        final JLabel labSurname = new JLabel("Cognome");
        labSurname.setBounds((int) (FrameSize.WIDTH.getValue() / 2), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C15.getDimension()), FrameSize.WIDTH.getValue() / 2, (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        labSurname.setFont(new Font(MYFONT, Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB4.getDimension())));
        this.add(labSurname);
        this.surname = new JTextField();
        this.surname.setBounds((int) (FrameSize.WIDTH.getValue() /  Dimension.W_C3.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C15.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C15.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(surname);
        //BOOTTONE LOGIN
        this.btnLogin = new JButton("Login");
        this.btnLogin.setBounds((int) (FrameSize.WIDTH.getValue() /  Dimension.W_C15.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C11.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C16.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C22.getDimension()));
        this.add(btnLogin);
        //BOTTONE REGISTRATI
        this.btnReg = new JButton("Registrati e accedi");
        this.btnReg.setBounds((int) (FrameSize.WIDTH.getValue() /  Dimension.W_C5.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C11.getDimension()), FrameSize.WIDTH.getValue() / 4, (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C22.getDimension()));
        this.add(btnReg);
        //BOTTONE TORNA AL MENU
        this.btnRetMenu = new JButton("Pagina precedente");
        this.btnRetMenu.setBounds((int) (FrameSize.WIDTH.getValue() /  Dimension.W_C4.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C0.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C14.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C22.getDimension()));
        this.add(btnRetMenu);
        //LABEL BENVENUTO
        this.labWelcome = new JLabel("Per accedere, devi inserire come username e password delle stringhe alfanumeriche (5-8 caratteri)");
        this.labWelcome.setBounds((int) (FrameSize.WIDTH.getValue() /  Dimension.W_C20.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C9.getDimension()), FrameSize.WIDTH.getValue(), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.labWelcome.setFont(new Font(MYFONT, Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB5.getDimension())));
        this.add(labWelcome);
        //LABEL PAGAMENTO
        final JLabel labPurchase = new JLabel("Inserisci i dati della tua carta di credito per il pagamento");
        labPurchase.setBounds((int) (FrameSize.WIDTH.getValue() /  Dimension.W_C20.getDimension()), (int) (FrameSize.HEIGHT.getValue() / 2), FrameSize.WIDTH.getValue(), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        labPurchase.setFont(new Font(MYFONT, Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB3.getDimension())));
        labPurchase.setForeground(Color.RED);
        this.add(labPurchase);
        //CARTA
        final JLabel labCard = new JLabel("Numero carta (16 cifre)");
        labCard.setBounds((int) (FrameSize.WIDTH.getValue() /  Dimension.W_C20.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C7.getDimension()), FrameSize.WIDTH.getValue() / 2, (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        labCard.setFont(new Font(MYFONT, Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB4.getDimension())));
        this.add(labCard);
        this.card = new JTextField();
        this.card.setBounds((int) (FrameSize.WIDTH.getValue() /  Dimension.W_C8.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C7.getDimension()), FrameSize.WIDTH.getValue() / 3, (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(card);
        //INTESTATARIO
        final JLabel labOwner = new JLabel("Nome intestatario");
        labOwner.setBounds((int) (FrameSize.WIDTH.getValue() /  Dimension.W_C20.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C5.getDimension()), FrameSize.WIDTH.getValue() / 2, (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        labOwner.setFont(new Font(MYFONT, Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB4.getDimension())));
        this.add(labOwner);
        this.owner = new JTextField();
        this.owner.setBounds((int) (FrameSize.WIDTH.getValue() /  Dimension.W_C8.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C5.getDimension()), FrameSize.WIDTH.getValue() / 3, (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(owner);
        //DATA
        final JLabel labDate = new JLabel("Data di scadenza (mm/aaaa)");
        labDate.setBounds((int) (FrameSize.WIDTH.getValue() /  Dimension.W_C20.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C3.getDimension()), FrameSize.WIDTH.getValue() / 2, (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        labDate.setFont(new Font(MYFONT, Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB4.getDimension())));
        this.add(labDate);
        this.date = new JTextField();
        this.date.setBounds((int) (FrameSize.WIDTH.getValue() /  Dimension.W_C8.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C3.getDimension()), FrameSize.WIDTH.getValue() / 3, (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(date);
        //CVC
        final JLabel labCvc = new JLabel("CVC carta (3 cifre)");
        labCvc.setBounds((int) (FrameSize.WIDTH.getValue() /  Dimension.W_C20.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C2.getDimension()), FrameSize.WIDTH.getValue() / 2, (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        labCvc.setFont(new Font(MYFONT, Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB4.getDimension())));
        this.add(labCvc);
        this.cvc = new JTextField();
        this.cvc.setBounds((int) (FrameSize.WIDTH.getValue() /  Dimension.W_C8.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C2.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C19.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C23.getDimension()));
        this.add(cvc);
        //BOTTONE PAGA
        this.btnPay = new JButton("Paga ora");
        this.btnPay.setBounds((int) (FrameSize.WIDTH.getValue() /  Dimension.W_C15.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C0.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C16.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C22.getDimension()));
        this.add(btnPay);
        //SFONDO
        final Color bluette = new Color(C1, C2, C3);
        this.setBackground(bluette);
        this.setLayout(null);
        this.setVisible(false);
    }
    @Override
    public void addLabel(final String n) {
        this.labWelcome.setText("Benvenuto " + n + ", concludi il tuo acquisto");
        this.labWelcome.setFont(new Font(MYFONT, Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB3.getDimension())));

    }
    @Override
    public void deleteLabel() {
        this.labWelcome.setText("Per accedere, devi inserire come username e password delle stringhe alfanumeriche (5-8 caratteri)");
        this.labWelcome.setFont(new Font(MYFONT, Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB5.getDimension())));

    }
    @Override
    public JPanel getPanelPurchase() {
        return this;
    }
    @Override
    public JButton getBtnRetMenu() {
        return this.btnRetMenu;
    }
    @Override
    public JButton getBtnLogin() {
        return this.btnLogin;
    }
    @Override
    public JButton getBtnReg() {
        return this.btnReg;
    }
    @Override
    public String getName() {
        return this.name.getText();
    }
    @Override
    public JButton getBtnPay() {
        return this.btnPay;
    }
    @Override
    public JTextField getTextUser() {
        return this.username;
    }
    @Override
    public JTextField getTextPass() {
        return this.password;
    }
    @Override
    public JTextField getTextUser2() {
        return this.username2;
    }
    @Override
    public JTextField getTextPass2() {
        return this.password2;
    }
    @Override
    public JTextField getTextName() {
        return this.name;
    }
    @Override
    public JTextField getTextSurname() {
        return this.surname;
    }
    @Override
    public JTextField getTextCard() {
        return this.card;
    }
    @Override
    public JTextField getTextOwner() {
        return this.owner;
    }
    @Override
    public JTextField getTextDate() {
        return this.date;
    }
    @Override
    public JTextField getTextCvc() {
        return this.cvc;
    }
}

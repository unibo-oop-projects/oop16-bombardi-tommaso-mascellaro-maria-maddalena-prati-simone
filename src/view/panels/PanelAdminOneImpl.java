package view.panels;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import model.admin.Pair;
import view.panels.interfaces.PanelAdminOne;

/**
 * panel admin one class.
 *
 */
public class PanelAdminOneImpl extends JPanel implements PanelAdminOne {

    private static final long serialVersionUID = 1L;
    private final JLabel labNameAmm;
    private final JLabel labgain;
    private final JLabel labgain1;
    private final JButton btnRetMenu;
    private final JButton btnAllOperation;
    private final JButton btnOperationUser;
    private final JButton btnOperationType;
    private final JButton btnOperationUserType;
    private final JButton btnLogout;
    private static final String FONT = "Tahoma";

    //COLORE
    private static final int C1 = 171;
    private static final int C2 = 205;
    private static final int C3 = 239;
    /**
     * panel admin one constructor.
     */
    public PanelAdminOneImpl() {
        super();
        this.labNameAmm = new JLabel();
        this.labNameAmm.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C20.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C25.getDimension()), (int) (FrameSize.WIDTH.getValue()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        this.labNameAmm.setFont(new Font(FONT, Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB1.getDimension())));
        this.add(labNameAmm);

        this.btnAllOperation = new JButton("Visualizza tutte le operazioni");
        this.btnAllOperation.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C20.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C19.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C1.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C22.getDimension()));
        this.btnAllOperation.setFont(new Font(FONT, Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB2.getDimension())));
        this.btnAllOperation.setOpaque(true);
        this.add(btnAllOperation);

        this.btnOperationType = new JButton("Visualizza le operazioni per tipo");
        this.btnOperationType.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C20.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C15.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C1.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C22.getDimension()));
        this.btnOperationType.setFont(new Font(FONT, Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB2.getDimension())));
        this.add(btnOperationType);

        this.btnOperationUser = new JButton("Visualizza le operazioni per utente");
        this.btnOperationUser.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C20.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C12.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C1.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C22.getDimension()));
        this.btnOperationUser.setFont(new Font(FONT, Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB2.getDimension())));
        this.add(btnOperationUser);

        this.btnOperationUserType = new JButton("Visualizza le operazioni per utente e per tipo");
        this.btnOperationUserType.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C20.getDimension()), (int) (FrameSize.HEIGHT.getValue() / 2), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C1.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C22.getDimension()));
        this.btnOperationUserType.setFont(new Font(FONT, Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB2.getDimension())));
        this.add(btnOperationUserType);

        this.labgain = new JLabel("");
        this.labgain.setBounds((int) (FrameSize.WIDTH.getValue() /  Dimension.W_C20.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C6.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C1.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C22.getDimension()));
        this.labgain.setFont(new Font(FONT, Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB2.getDimension())));
        this.add(labgain);

        this.labgain1 = new JLabel("");
        this.labgain1.setBounds((int) (FrameSize.WIDTH.getValue() /  Dimension.W_C20.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C4.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C1.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C22.getDimension()));
        this.labgain1.setFont(new Font(FONT, Font.PLAIN, (int) (FrameSize.WIDTH.getValue() / Dimension.FONT_LAB2.getDimension())));
        this.add(labgain1);

        this.btnRetMenu = new JButton("Torna al menu'");
        this.btnRetMenu.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C3.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C1.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        this.add(btnRetMenu);

        this.btnLogout = new JButton("Logout");
        this.btnLogout.setBounds((int) (FrameSize.WIDTH.getValue() / Dimension.W_C8.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C1.getDimension()), (int) (FrameSize.WIDTH.getValue() / Dimension.W_C12.getDimension()), (int) (FrameSize.HEIGHT.getValue() / Dimension.H_C21.getDimension()));
        this.add(btnLogout);

        final Color bluette = new Color(C1, C2, C3);
        this.setBackground(bluette);

        this.setLayout(null);
        this.setVisible(false);
    }
    @Override
    public void setLabel(final Pair<String, String> gain) {
        this.labgain.setText("Incasso totale del negozio: " + gain.getX() + " Euro");
        this.labgain1.setText("Guadagno totale del negozio: " + gain.getY() + " Euro");
    }
    @Override
    public void addLabelAmm(final String name) {
        this.labNameAmm.setText("Benvenuto " + name);
    }
    @Override
    public JPanel getPanelAdminOne() {
        return this;
    }

    @Override
    public JButton getBtnRetMenu() {
        return this.btnRetMenu;
    }

    @Override
    public JButton getBtnAllOperation() {
        return this.btnAllOperation;
    }
    @Override
    public JButton getBtnOperationUser() {
        return this.btnOperationUser;
    }

    @Override
    public JButton getBtnOperationType() {
        return this.btnOperationType;
    }

    @Override
    public JButton getBtnOperationUserType() {
        return this.btnOperationUserType;
    }

    @Override
    public JButton getBtnLogout() {
        return this.btnLogout;
    }
}

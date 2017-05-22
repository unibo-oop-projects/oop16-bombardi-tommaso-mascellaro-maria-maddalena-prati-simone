package view.panels.interfaces;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JTextField;
/**
 * 
 * panel instructor interface.
 *
 */
public interface PanelInstructor {
    /**
     * 
     * @return panel instructor
     */
    JPanel getPanelInstructor();
    /**
     * 
     * @return button for the previous panel
     */
    JButton getBtnRetMenu();
    /**
     * 
     * @return button for the panel cart
     */
    JButton getBtnCart();
    /**
     * 
     * @return button for add object to cart
     */
    JButton getBtnAddCart();
    /**
     * 
     * @return students number
     */
    String getNum();
    /**
     * 
     * @return type of instructor
     */
    String getInstructor();
    /**
     * 
     * @return season
     */
    String getSeason();
    /**
     * remove label price.
     */
    void removePriceLabel();
    /**
     * 
     * @return textField students number
     */
    JTextField getTextNum();
    /**
     * 
     * @return comboBox Season
     */
    JComboBox<String> getComboSeason();
    /**
     * 
     * @return comboBox Instructor
     */
    JComboBox<String> getComboInstructor();

}

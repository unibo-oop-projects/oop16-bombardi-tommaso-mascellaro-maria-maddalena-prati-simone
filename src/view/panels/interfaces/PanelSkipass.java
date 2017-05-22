package view.panels.interfaces;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JTextField;
/**
 * 
 * panel skipass interface.
 *
 */
public interface PanelSkipass {
    /**
     * 
     * @return panel skipass
     */
    JPanel getPanelSkipass();
    /**
     * 
     * @return button for previous panel
     */
    JButton getBtnReturnMenu();
    /**
     * 
     * @return button for panel cart
     */
    JButton getBtnCart();
    /**
     * 
     * @return button for add skipass to cart
     */
    JButton getBtnAddCart();
    /**
     * 
     * @return days
     */
    String getDay();
    /**
     * 
     * @return season
     */
    String getSeason();
    /**
     * 
     * @return quantity
     */
    JTextField getTextNum();
    /**
     * 
     * @return comboBox days
     */
    JComboBox<String> getComboDays();
    /**
     * 
     * @return comboBox season
     */
    JComboBox<String> getComboSeason();
    /**
     * remove label price.
     */

    void removeLabel();

}

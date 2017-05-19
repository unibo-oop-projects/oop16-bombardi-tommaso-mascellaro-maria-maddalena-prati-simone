package view.panels.interfaces;

import java.util.Optional;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JTextField;

import model.admin.enums.Object2;
/**
 * 
 * panel rent details interface.
 *
 */
public interface PanelRentDetails {
    /**
     * 
     * @return panel rent details
     */
    JPanel getPanelRentDetails();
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
     * @return price object
     */
    JButton getPrice();
    /**
     * 
     * @return season
     */
    String getSeason();
    /**
     * 
     * @return object to rent
     */
    Optional<Object2> getObj();
    /**
     * 
     * @param ob
     *          object
     */
    void setObject(Object2 ob);
    /**
     * reset object.
     */
    void resetObject();
    /**
     * add details to panel.
     */
    void addDetails();
    /**
     * remove details panel.
     */
    void removeDetails();
    /**
     * 
     * @param s
     *      label price
     */
    void setPriceLabel(String s);
    /**
     * remove label price.
     */
    void removePriceLabel();
    /**
     * 
     * @return textField days
     */
    JTextField getTextDays();
    /**
     * 
     * @return textField number object
     */
    JTextField getTextNum();
    /**
     * 
     * @return comboBox season
     */
    JComboBox<String> getComboSeason();
    /**
     * 
     * @return comboBox size
     */
    JComboBox<String> getComboSize();
}

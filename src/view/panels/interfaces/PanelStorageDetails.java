package view.panels.interfaces;

import java.util.Optional;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;

import model.admin.enums.Object2;
/**
 * 
 * panel storage interface.
 *
 */
public interface PanelStorageDetails {
    /**
     * 
     * @return panel storage details
     */
    JPanel getPanelStorageDetails();
    /**
     * 
     * @return button for previous panel
     */
    JButton getBtnRetMenu();
    /**
     * 
     * @return button for panel cart
     */
    JButton getBtnCart();
    /**
     * 
     * @return button for add object to cart
     */
    JButton getBtnAddCart();
    /**
     * 
     * @return button for object price
     */
    JButton getPrice();
    /**
     * 
     * @return object to storage
     */
    Optional<Object2> getObj();
    /**
     * 
     * @param ob
     *          object
     */
    void setObject(Object2 ob);
    /**
     * delete object.
     */
    void resetObject();
    /**
     * add details.
     */
    void addDetails();
    /**
     * remove details.
     */
    void removeDetails();
    /**
     * 
     * @param s
     *        label price
     */
    void setPriceLabel(String s);
    /**
     * 
     * @return textField days
     */
    JTextField getTextDays();
    /**
     * 
     * @return textField num
     */
    JTextField getTextNum();
    /**
     * remove label price.
     */
    void removePriceLabel();
}

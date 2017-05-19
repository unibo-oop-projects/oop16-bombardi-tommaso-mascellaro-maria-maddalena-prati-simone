package view.panels.interfaces;


import java.util.Optional;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JTextField;

import model.admin.enums.Object1;
/**
 * 
 * panel by details interface.
 *
 */
public interface PanelBuyDetails {
    /**
     * 
     * @return panel whit details
     */
    JPanel getPanelBuyDetails();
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
     * @return button for add label price to the panel
     */
    JButton getPrice();
    /**
     * 
     * @return object
     */
    Optional<Object1> getObj();
    /**
     * 
     * @return number object textField 
     */
    JTextField getTextNum();
    /**
     * 
     * @return comboBox size
     */
    JComboBox<String> getComboSize();
    /**
     * 
     * @param ob
     *          object to buy
     */
    void setObject(Object1 ob);
    /**
     * reset object.
     */
    void resetObject();
    /**
     *  add details to the panel.
     */
    void addDetails();
    /**
     *  remove detail in the panel.
     */
    void removeDetails();
    /**
     * 
     * @param s
     *          object price
     */
    void setPriceLabel(String s);
    /**
     * remove label in the panel.
     */
    void removeLabel();
}

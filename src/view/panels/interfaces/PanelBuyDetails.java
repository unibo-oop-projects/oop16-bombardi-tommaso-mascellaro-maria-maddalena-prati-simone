package view.panels.interfaces;

import javax.swing.JButton;

import model.admin.products.BuyObject;
/**
 * 
 * panel by details interface.
 *
 */
public interface PanelBuyDetails extends Panel {
    /**
     * 
     * @return button for the panel cart
     */
    JButton getBtnCart();
    /**
     * 
     * @param ob
     *          object to buy
     */
    void setObject(BuyObject ob);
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
}

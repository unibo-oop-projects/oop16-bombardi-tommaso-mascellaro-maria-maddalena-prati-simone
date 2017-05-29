package view.panels.interfaces;

import javax.swing.JButton;

import model.admin.products.RentObject;
/**
 * 
 * panel rent details interface.
 *
 */
public interface PanelRentDetails  extends Panel {
    /**
     * 
     * @return button for the panel cart
     */
    JButton getBtnCart();
    /**
     * 
     * @param ob
     *          object
     */
    void setObject(RentObject ob);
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
}

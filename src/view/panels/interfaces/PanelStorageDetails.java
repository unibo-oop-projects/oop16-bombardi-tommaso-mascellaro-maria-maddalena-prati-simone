package view.panels.interfaces;

import javax.swing.JButton;

import model.admin.products.Object2;
/**
 * 
 * panel storage interface.
 *
 */
public interface PanelStorageDetails extends Panel {
    /**
     * 
     * @return button for panel cart
     */
    JButton getBtnCart();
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

}

package view.panels.interfaces;

import java.util.Map;

import javax.swing.JButton;

import model.admin.products.RentObject;
/**
 * 
 * panel storage interface.
 *
 */
public interface PanelStorage  extends Panel {
    /**
     * 
     * @return button for panel cart
     */
    JButton getBtnCart();
    /**
     * 
     * @return map with buttons of the items to storage
     */
    Map<JButton, RentObject> getBtnObj();
}

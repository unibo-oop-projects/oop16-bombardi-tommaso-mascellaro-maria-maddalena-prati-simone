package view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import controller.ControllerImpl;
import controller.interfaces.Controller;
import model.admin.Pair;
import model.admin.enums.Instructor;
import model.admin.enums.Operation;
import model.admin.enums.Season;
import model.admin.enums.Skipass;
import view.panels.FrameSize;
import view.panels.PanelAdminOneImpl;
import view.panels.PanelBaseImpl;
import view.panels.PanelBuyDetailsImpl;
import view.panels.PanelBuyImpl;
import view.panels.PanelCartImpl;
import view.panels.PanelInstructorImpl;
import view.panels.PanelLoginAdminImpl;
import view.panels.PanelPurchaseImpl;
import view.panels.PanelRentDetailsImpl;
import view.panels.PanelRentImpl;
import view.panels.PanelSkipassImpl;
import view.panels.PanelStorageDetailsImpl;
import view.panels.PanelStorageImpl;
import view.panels.PanelTableImpl;
import view.panels.PanelUserOneImpl;
import view.panels.interfaces.PanelAdminOne;
import view.panels.interfaces.PanelBase;
import view.panels.interfaces.PanelBuy;
import view.panels.interfaces.PanelBuyDetails;
import view.panels.interfaces.PanelCart;
import view.panels.interfaces.PanelInstructor;
import view.panels.interfaces.PanelLoginAdmin;
import view.panels.interfaces.PanelPurchase;
import view.panels.interfaces.PanelRent;
import view.panels.interfaces.PanelRentDetails;
import view.panels.interfaces.PanelSkipass;
import view.panels.interfaces.PanelStorage;
import view.panels.interfaces.PanelStorageDetails;
import view.panels.interfaces.PanelTable;
import view.panels.interfaces.PanelUserOne;

/**
 * 
 * SkiCenter GUI.
 *
 */
public class SkiCenterGUI extends JFrame  {
    private static final long serialVersionUID = 1L;
    private final transient Controller ci;
    private final PanelBase panelBasicObj;
    private final PanelLoginAdmin panelLoginAdminObj;
    private final PanelUserOne panelUserOneObj;
    private final PanelSkipass panelSkipassObj;
    private final PanelAdminOne panelAdminOneObj;
    private final PanelBuy panelBuyObj;
    private final PanelRent panelRentObj;
    private final PanelInstructor panelInstructorObj;
    private final PanelStorage panelStorageObj;
    private final PanelTable panelTableObj;
    private final PanelCart panelCartObj;
    private final PanelPurchase panelPurchaseObj;
    private final PanelBuyDetails panelBuyDetailsObj;
    private final PanelRentDetails panelRentDetailsObj;
    private final PanelStorageDetails panelStorageDetailsObj;
    private static final String MESSAGE1 = "Il numero di oggetti deve essere compreso tra 1 e 10 e il numero di giorni tra 1 e 20";
    private static final String MESSAGE2 = "Prodotto aggiunto al carrello";
    //cambia i pannelli, rp � il pannello da rimuovere, ap quello da aggiungere
    private void switchPanel(final JPanel rp, final JPanel ap) {
        panelBasicObj.getPanelBase().remove(rp);
        panelBasicObj.getPanelBase().add(ap);
        ap.setVisible(true);
        rp.setVisible(false);
    }
    //stampa il carrello
    private void printCart() {
        for (final Integer i : ci.getCart().keySet()) {
            panelCartObj.addTableRow(i, ci.getCart().get(i));
            panelCartObj.addLabelPrice(ci.getCartPrice());
            panelCartObj.getBtnDeleteCart().setEnabled(true);
            panelCartObj.getBtnDeleteOperation().setEnabled(true);
            panelCartObj.getBtnFinishOp().setEnabled(true);
            panelCartObj.getOp().setEnabled(true);
        }
        if (ci.getCart().keySet().isEmpty()) {
            panelCartObj.addLabelPrice("0,00");
            panelCartObj.getBtnDeleteCart().setEnabled(false);
            panelCartObj.getBtnDeleteOperation().setEnabled(false);
            panelCartObj.getBtnFinishOp().setEnabled(false);
            panelCartObj.getOp().setEnabled(false);
        }
    }
    //disabilita
    private void disableComp() {
        panelPurchaseObj.getBtnPay().setEnabled(true);
        panelPurchaseObj.getTextUser().setEnabled(false);
        panelPurchaseObj.getTextUser2().setEnabled(false);
        panelPurchaseObj.getTextPass().setEnabled(false);
        panelPurchaseObj.getTextPass2().setEnabled(false);
        panelPurchaseObj.getTextName().setEnabled(false);
        panelPurchaseObj.getTextSurname().setEnabled(false);
        panelPurchaseObj.getBtnLogin().setEnabled(false);
        panelPurchaseObj.getBtnReg().setEnabled(false);
        panelPurchaseObj.getTextCard().setEnabled(true);
        panelPurchaseObj.getTextOwner().setEnabled(true);
        panelPurchaseObj.getTextDate().setEnabled(true);
        panelPurchaseObj.getTextCvc().setEnabled(true);
    }

    private void enableComp() {
        panelPurchaseObj.getBtnPay().setEnabled(false);
        panelPurchaseObj.getTextUser().setEnabled(true);
        panelPurchaseObj.getTextUser2().setEnabled(true);
        panelPurchaseObj.getTextPass().setEnabled(true);
        panelPurchaseObj.getTextPass2().setEnabled(true);
        panelPurchaseObj.getTextName().setEnabled(true);
        panelPurchaseObj.getTextSurname().setEnabled(true);
        panelPurchaseObj.getBtnLogin().setEnabled(true);
        panelPurchaseObj.getBtnReg().setEnabled(true);
        panelPurchaseObj.getTextCard().setEnabled(false);
        panelPurchaseObj.getTextOwner().setEnabled(false);
        panelPurchaseObj.getTextDate().setEnabled(false);
        panelPurchaseObj.getTextCvc().setEnabled(false);
    }

    private void setTextEmpty(final JTextField text) {
        text.setText("");
    }

    private void resetComboBox(final JComboBox<String> jcb) {
        jcb.setSelectedIndex(0);
        }

    private void resetTextField(final JTextField text) {
        text.setText("1");
    }

    /**
     * Constructor for SkiCenter.
     * @throws IOException
     *              ioException
     */
    public SkiCenterGUI() throws IOException {
        super();
        this.ci  = new ControllerImpl();
        this.panelBasicObj = new PanelBaseImpl();
        this.panelLoginAdminObj = new PanelLoginAdminImpl();
        this.panelUserOneObj = new PanelUserOneImpl();
        this.panelSkipassObj = new PanelSkipassImpl();
        this.panelAdminOneObj  = new PanelAdminOneImpl();
        this.panelBuyObj = new PanelBuyImpl();
        this.panelRentObj = new PanelRentImpl();
        this.panelInstructorObj = new PanelInstructorImpl();
        this.panelStorageObj = new PanelStorageImpl();
        this.panelTableObj = new PanelTableImpl();
        this.panelCartObj = new PanelCartImpl();
        this.panelPurchaseObj = new PanelPurchaseImpl();
        this.panelBuyDetailsObj = new PanelBuyDetailsImpl();
        this.panelRentDetailsObj = new PanelRentDetailsImpl();
        this.panelStorageDetailsObj = new PanelStorageDetailsImpl();

        panelBasicObj.getPanelBase().add(panelBasicObj.getPanelWelcome());
        panelBasicObj.getPanelWelcome().setVisible(true);

        /////////////////////////////PANNELLI UTENTE ///////////////////////////////
        //VAI AL MENU USER
        panelBasicObj.getBtnUserPanel().addActionListener(new ActionListener() {
            public void actionPerformed(final ActionEvent arg0) {
                switchPanel(panelBasicObj.getPanelWelcome(), panelUserOneObj.getPanelUserOne());
            }
        });
        //TORNA AL PANNELLO WELCOME
        panelUserOneObj.getBtnTornaMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                switchPanel(panelUserOneObj.getPanelUserOne(), panelBasicObj.getPanelWelcome());
            }
        });
        //VAI ALLA PAGINA SKIPASS
        panelUserOneObj.getBtnSkipass().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                switchPanel(panelUserOneObj.getPanelUserOne(), panelSkipassObj.getPanelSkipass());
                }
        });
        //TORNA AL MENU USER
        panelSkipassObj.getBtnReturnMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                switchPanel(panelSkipassObj.getPanelSkipass(), panelUserOneObj.getPanelUserOne());
            }
        });
        //VAI ALLA PAGINA DI ACQUISTI
        panelUserOneObj.getBtnBuy().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                switchPanel(panelUserOneObj.getPanelUserOne(), panelBuyObj.getPanelBuy());
            }
        });
        panelBuyObj.getBtnRetMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                switchPanel(panelBuyObj.getPanelBuy(), panelUserOneObj.getPanelUserOne());
            }
        });
        //VAI AL DETTAGLIO ACQUSTI
        for (final JButton jb : panelBuyObj.getBtnObj().keySet()) {
            jb.addActionListener(new ActionListener() {
                public void actionPerformed(final ActionEvent e) {
                    panelBuyDetailsObj.setObject(panelBuyObj.getBtnObj().get(jb));
                    switchPanel(panelBuyObj.getPanelBuy(), panelBuyDetailsObj.getPanelBuyDetails());
                    panelBuyDetailsObj.addDetails();
                }
            });
            }
        panelBuyDetailsObj.getBtnRetMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                panelBuyDetailsObj.resetObject();
                panelBuyDetailsObj.removeDetails();
                switchPanel(panelBuyDetailsObj.getPanelBuyDetails(), panelBuyObj.getPanelBuy());
            }
        });
        panelBuyDetailsObj.getPrice().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent arg0) {
                try {
                    panelBuyDetailsObj.setPriceLabel(ci.getBuyPrice(panelBuyDetailsObj.getObj().get(), panelBuyDetailsObj.getTextNum().getText()));
                } catch (IllegalArgumentException exc) {
                    JOptionPane.showMessageDialog(null, "Il numero di oggetti deve essere compreso tra 1 e 10");
                    panelBuyDetailsObj.removeLabel();
                    resetTextField(panelBuyDetailsObj.getTextNum());
                    resetComboBox(panelBuyDetailsObj.getComboSize());
                }
            }
        });
        //VAI ALLA PAGINA DI NOLEGGIO
        panelUserOneObj.getBtnRent().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent arg0) {
                switchPanel(panelUserOneObj.getPanelUserOne(), panelRentObj.getPanelRent());
            }
        });
        panelRentObj.getBtnReturnMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent arg0) {
                switchPanel(panelRentObj.getPanelRent(), panelUserOneObj.getPanelUserOne());
            }
        });
        //VAI AL DETTAGLIO NOLEGGIO
        for (final JButton jb : panelRentObj.getBtnObj().keySet()) {
            jb.addActionListener(new ActionListener() {
                public void actionPerformed(final ActionEvent e) {
                    panelRentDetailsObj.setObject(panelRentObj.getBtnObj().get(jb));
                    switchPanel(panelRentObj.getPanelRent(), panelRentDetailsObj.getPanelRentDetails());
                    panelRentDetailsObj.addDetails();
                }
            });
        }
        panelRentDetailsObj.getBtnRetMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                panelRentDetailsObj.resetObject();
                panelRentDetailsObj.removeDetails();
                switchPanel(panelRentDetailsObj.getPanelRentDetails(), panelRentObj.getPanelRent());
            }
        });
        panelRentDetailsObj.getPrice().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent arg0) {
                try {
                    panelRentDetailsObj.setPriceLabel(ci.getRentPrice(panelRentDetailsObj.getObj().get(), panelRentDetailsObj.getTextNum().getText(), panelRentDetailsObj.getTextDays().getText(), ci.getSeason(panelRentDetailsObj.getSeason())));
                } catch (IllegalArgumentException exc) {
                    JOptionPane.showMessageDialog(null, MESSAGE1);
                    resetTextField(panelRentDetailsObj.getTextNum());
                    resetTextField(panelRentDetailsObj.getTextDays());
                    resetComboBox(panelRentDetailsObj.getComboSeason());
                    resetComboBox(panelRentDetailsObj.getComboSize());
                    panelRentDetailsObj.removePriceLabel();
                }
                }
        });
        //VAI ALLA PAGINA DEL MAESTRO
        panelUserOneObj.getBtnInstructor().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent arg0) {
                switchPanel(panelUserOneObj.getPanelUserOne(), panelInstructorObj.getPanelInstructor());
            }
        });
        panelInstructorObj.getBtnRetMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent arg0) {
                switchPanel(panelInstructorObj.getPanelInstructor(), panelUserOneObj.getPanelUserOne());
            }
        });
        //VAI AL PANNELLO DI DEPOSITO
        panelUserOneObj.getBtnStorage().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent arg0) {
                switchPanel(panelUserOneObj.getPanelUserOne(), panelStorageObj.getPanelStorage());
            }
        });
        panelStorageObj.getBtnReturnMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent arg0) {
                switchPanel(panelStorageObj.getPanelStorage(), panelUserOneObj.getPanelUserOne());
            }
        });
        //VAI AL DETTAGLIO DEPOSITO
        for (final JButton jb : panelStorageObj.getBtnObj().keySet()) {
            jb.addActionListener(new ActionListener() {
                public void actionPerformed(final ActionEvent e) {
                    panelStorageDetailsObj.setObject(panelStorageObj.getBtnObj().get(jb));
                    switchPanel(panelStorageObj.getPanelStorage(), panelStorageDetailsObj.getPanelStorageDetails());
                    panelStorageDetailsObj.addDetails();
                }
            });
        }
        panelStorageDetailsObj.getBtnRetMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                panelStorageDetailsObj.resetObject();
                panelStorageDetailsObj.removeDetails();
                switchPanel(panelStorageDetailsObj.getPanelStorageDetails(), panelStorageObj.getPanelStorage());
            }
        });
        panelStorageDetailsObj.getPrice().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent arg0) {
                try {
                    panelStorageDetailsObj.setPriceLabel(ci.getStoragePrice(panelStorageDetailsObj.getObj().get(), panelStorageDetailsObj.getTextNum().getText(), panelStorageDetailsObj.getTextDays().getText()));
                } catch (IllegalArgumentException exc) {
                    JOptionPane.showMessageDialog(null, MESSAGE1);
                    resetTextField(panelStorageDetailsObj.getTextNum());
                    resetTextField(panelStorageDetailsObj.getTextDays());
                    panelStorageDetailsObj.removePriceLabel();
                }
            }
        });
        //VAI AL CARRELLO
        panelUserOneObj.getBtnCart().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                printCart();
                switchPanel(panelUserOneObj.getPanelUserOne(), panelCartObj.getPanelCart());
            }
        });
        panelSkipassObj.getBtnCart().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                printCart();
                switchPanel(panelSkipassObj.getPanelSkipass(), panelCartObj.getPanelCart());
            }
        });
        panelRentObj.getBtnCart().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                printCart();
                switchPanel(panelRentObj.getPanelRent(), panelCartObj.getPanelCart());
            }
        });
        panelRentDetailsObj.getBtnCart().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                printCart();
                panelRentDetailsObj.removeDetails();
                switchPanel(panelRentDetailsObj.getPanelRentDetails(), panelCartObj.getPanelCart());
            }
        });
        panelBuyObj.getBtnCart().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                printCart();
                switchPanel(panelBuyObj.getPanelBuy(), panelCartObj.getPanelCart());
            }
        });
        panelBuyDetailsObj.getBtnCart().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                printCart();
                panelBuyDetailsObj.removeDetails();
                switchPanel(panelBuyDetailsObj.getPanelBuyDetails(), panelCartObj.getPanelCart());
            }
        });
        panelInstructorObj.getBtnCart().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                printCart();
                switchPanel(panelInstructorObj.getPanelInstructor(), panelCartObj.getPanelCart());
            }
        });
        panelStorageObj.getBtnCart().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                printCart();
                switchPanel(panelStorageObj.getPanelStorage(), panelCartObj.getPanelCart());
            }
        });
        panelStorageDetailsObj.getBtnCart().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                printCart();
                panelStorageDetailsObj.removeDetails();
                switchPanel(panelStorageDetailsObj.getPanelStorageDetails(), panelCartObj.getPanelCart());
            }
        });
        panelCartObj.getBtnRetMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                panelCartObj.deleteTable();
                switchPanel(panelCartObj.getPanelCart(), panelUserOneObj.getPanelUserOne());
            }
        });
        //AGGIUNGI AL CARRELLO IL MAESTRO
        panelInstructorObj.getBtnAddCart().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                final Instructor ore = ci.getInstructor(panelInstructorObj.getInstructor());
                final Season s = ci.getSeason(panelInstructorObj.getSeason());
                try {
                    ci.addInstructor(ore, panelInstructorObj.getNum(), s);
                    JOptionPane.showMessageDialog(null, MESSAGE2);
                } catch (IllegalArgumentException exception) {
                    JOptionPane.showMessageDialog(null, "Il numero di allievi deve essere compreso tra 1 e 4");
                }
                resetTextField(panelInstructorObj.getTextNum());
                resetComboBox(panelInstructorObj.getComboInstructor());
                resetComboBox(panelInstructorObj.getComboSeason());
                panelInstructorObj.removePriceLabel();
            }
        });

        //AGGIUNGI AL CARRELLO LO SKIPASS
        panelSkipassObj.getBtnAddCart().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent arg0) {
                final Season s = ci.getSeason(panelSkipassObj.getSeason());
                final Skipass d = ci.getSkipass(panelSkipassObj.getDay());
                try {
                    ci.addSkipass(d, panelSkipassObj.getTextNum().getText(), s);
                    JOptionPane.showMessageDialog(null, MESSAGE2);
                } catch (IllegalArgumentException exception) {
                    JOptionPane.showMessageDialog(null, "Il numero di skipass deve essere compreso tra 1 e 10");
                }
                resetTextField(panelSkipassObj.getTextNum());
                resetComboBox(panelSkipassObj.getComboSeason());
                resetComboBox(panelSkipassObj.getComboDays());
                panelSkipassObj.removeLabel();
            }
        });
        //AGGIUNGI AL CARRELLO UN ACQUISTO OGGETTO
        panelBuyDetailsObj.getBtnAddCart().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent arg0) {
                try {
                    ci.addBuyObject(panelBuyDetailsObj.getObj().get(), panelBuyDetailsObj.getTextNum().getText());
                    JOptionPane.showMessageDialog(null, MESSAGE2);
                } catch (IllegalArgumentException exception) {
                    JOptionPane.showMessageDialog(null, "Il numero di oggetti deve essere compreso tra 1 e 10");
                }
                panelBuyDetailsObj.removeLabel();
                resetTextField(panelBuyDetailsObj.getTextNum());
                resetComboBox(panelBuyDetailsObj.getComboSize());
            }
        });
        //AGGIUNGI AL CARRELLO UN NOLEGGIO
        panelRentDetailsObj.getBtnAddCart().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent arg0) {
                try {
                    ci.addRentObject(panelRentDetailsObj.getObj().get(), panelRentDetailsObj.getTextNum().getText(), panelRentDetailsObj.getTextDays().getText(), ci.getSeason(panelRentDetailsObj.getSeason()));
                    JOptionPane.showMessageDialog(null, MESSAGE2);
                } catch (IllegalArgumentException exception) {
                    JOptionPane.showMessageDialog(null, MESSAGE1);
                }
                resetTextField(panelRentDetailsObj.getTextDays());
                resetTextField(panelRentDetailsObj.getTextNum());
                resetComboBox(panelRentDetailsObj.getComboSeason());
                resetComboBox(panelRentDetailsObj.getComboSize());
                panelRentDetailsObj.removePriceLabel();
            }
        });
        //AGGIUNGI AL CARRELLO UN DEPOSITO
        panelStorageDetailsObj.getBtnAddCart().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent arg0) {
                try {
                    ci.addStorage(panelStorageDetailsObj.getObj().get(), panelStorageDetailsObj.getTextNum().getText(), panelStorageDetailsObj.getTextDays().getText());
                    JOptionPane.showMessageDialog(null, MESSAGE2);
                } catch (IllegalArgumentException exception) {
                    JOptionPane.showMessageDialog(null, MESSAGE1);
                }
                resetTextField(panelStorageDetailsObj.getTextDays());
                resetTextField(panelStorageDetailsObj.getTextNum());
                panelStorageDetailsObj.removePriceLabel();
            }
        });
        //ELIMINA TUTTO IL CARRELLO
        panelCartObj.getBtnDeleteCart().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent arg0) {
                ci.removeAllOperations();
                panelCartObj.deleteTable();
                printCart();
                panelCartObj.addLabelPrice("0,00");
            }
        });
        //ELIMINA UN'OPERAZIONE
        panelCartObj.getBtnDeleteOperation().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent arg0) {
                try {
                    ci.removeOperation(panelCartObj.getOperationDelete());
                } catch (IllegalArgumentException e) {
                    JOptionPane.showMessageDialog(null, "L'operazione inserita non e' presente nel carrello");
                }
                panelCartObj.deleteTable();
                printCart();
                panelCartObj.getOp().setText("");
            }
        });
        //VAI ALLA PAGINA DI ACQUISTO CON LOGIN
        panelCartObj.getBtnFinishOp().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                enableComp();
                switchPanel(panelCartObj.getPanelCart(), panelPurchaseObj.getPanelPurchase());
            }
        });
        panelPurchaseObj.getBtnRetMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                switchPanel(panelPurchaseObj.getPanelPurchase(), panelCartObj.getPanelCart());
                enableComp();
                setTextEmpty(panelPurchaseObj.getTextUser());
                setTextEmpty(panelPurchaseObj.getTextPass());
                setTextEmpty(panelPurchaseObj.getTextUser2());
                setTextEmpty(panelPurchaseObj.getTextPass2());
                setTextEmpty(panelPurchaseObj.getTextName());
                setTextEmpty(panelPurchaseObj.getTextSurname());
                setTextEmpty(panelPurchaseObj.getTextCard());
                setTextEmpty(panelPurchaseObj.getTextOwner());
                setTextEmpty(panelPurchaseObj.getTextDate());
                setTextEmpty(panelPurchaseObj.getTextCvc());
                panelPurchaseObj.deleteLabel();
            }
        });
        //LOGIN UTENTE REGISTRATO
        panelPurchaseObj.getBtnLogin().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent arg0) {
                boolean login = true;
                try {
                    ci.loginUser(panelPurchaseObj.getTextUser().getText(), panelPurchaseObj.getTextPass().getText());
                } catch (final IllegalArgumentException exc) {
                    JOptionPane.showMessageDialog(null, "Username e password devono avere da 5 a 8 caratteri");
                    login = false;
                } catch (final UnsupportedOperationException exc) {
                    JOptionPane.showMessageDialog(null, "Le credenziali non corrispondono a nessun utente");
                    login = false;
                }
                if (login) {
                    JOptionPane.showMessageDialog(null, "Login effettuato correttamente");
                    panelPurchaseObj.addLabel(ci.getCurrentUser().get());
                    disableComp();
                } else {
                    setTextEmpty(panelPurchaseObj.getTextUser());
                    setTextEmpty(panelPurchaseObj.getTextPass());    
                }
            }
        });
        //REGISTRAZIONE NUOVO UTENTE
        panelPurchaseObj.getBtnReg().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                boolean login = true;
                try {
                    ci.registerUser(new Pair<String, String>(panelPurchaseObj.getTextUser2().getText(), panelPurchaseObj.getTextPass2().getText()), 
                            new Pair<String, String>(panelPurchaseObj.getTextName().getText(), panelPurchaseObj.getTextSurname().getText()));

                } catch (IllegalArgumentException exc) {
                    JOptionPane.showMessageDialog(null, "Le credenziali devono essere stringhe alfanumeriche (5-8 caratteri) e devi inserire un nome esistente");
                    login = false;
                } catch (IllegalStateException exc) {
                    JOptionPane.showMessageDialog(null, "Le credenziali inserite corrispondono a un altro utente gia' registrato");
                    login = false;
                } catch (UnsupportedOperationException exc) {
                    System.err.println("Utente non memorizzato correttamente su file");
                }
                if (login) {
                    JOptionPane.showMessageDialog(null, "Registrazione effettuata correttamente");
                    disableComp();
                    panelPurchaseObj.addLabel(ci.getCurrentUser().get());
                }
            }
        });
        //PAGA
        panelPurchaseObj.getBtnPay().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent arg0) {
                boolean pay = true;
                try {
                    ci.pay(new Pair<String, String>(panelPurchaseObj.getTextOwner().getText(), panelPurchaseObj.getTextCard().getText()),
                            new Pair<String, String>(panelPurchaseObj.getTextDate().getText(), panelPurchaseObj.getTextCvc().getText()));
                } catch (IllegalArgumentException exc) {
                    pay = false;
                    JOptionPane.showMessageDialog(null, "Non e' stata inserita una carta valida");
                }
                if (pay) {
                    try {
                        ci.completeOperations();
                    } catch (IllegalArgumentException exc) {
                        System.err.println("Operazioni non memorizzate correttamente su file");
                    }
                    JOptionPane.showMessageDialog(null, "Pagamento effettuato con successo");
                    switchPanel(panelPurchaseObj.getPanelPurchase(), panelUserOneObj.getPanelUserOne());
                    panelCartObj.deleteTable();
                    setTextEmpty(panelPurchaseObj.getTextUser());
                    setTextEmpty(panelPurchaseObj.getTextPass());
                    setTextEmpty(panelPurchaseObj.getTextUser2());
                    setTextEmpty(panelPurchaseObj.getTextPass2());
                    setTextEmpty(panelPurchaseObj.getTextName());
                    setTextEmpty(panelPurchaseObj.getTextSurname());
                    setTextEmpty(panelPurchaseObj.getTextCard());
                    setTextEmpty(panelPurchaseObj.getTextOwner());
                    setTextEmpty(panelPurchaseObj.getTextDate());
                    setTextEmpty(panelPurchaseObj.getTextCvc());
                    panelPurchaseObj.deleteLabel();
                }
            }
        });
        //////////////////////////////////PANNELLI AMMINISTRATORE////////////////////////////////
        //VAI AL PANNELLO DI LOGIN AMMINISTRATORE
        panelBasicObj.getBtnAdminPanel().addActionListener(new ActionListener() {
            public void actionPerformed(final ActionEvent arg0) {
                if (ci.getCurrentAdmin().isPresent()) {
                    switchPanel(panelBasicObj.getPanelWelcome(), panelAdminOneObj.getPanelAdminOne());
                } else {
                    switchPanel(panelBasicObj.getPanelWelcome(), panelLoginAdminObj.getLoginAdminPanel());
                }
            }
        });
        //FA IL LOGIN DELL'AMMINISTRATORE
        panelLoginAdminObj.getBtnLogin().addActionListener(new ActionListener() {
            public void actionPerformed(final ActionEvent e) {
                boolean login = true;
                try {
                    ci.loginAdmin(panelLoginAdminObj.getUsername().getText(), panelLoginAdminObj.getPassword().getText());
                } catch (final IllegalArgumentException exc) {
                    JOptionPane.showMessageDialog(null, "Username e password devono avere da 5 a 8 caratteri");
                    login = false;
                } catch (final UnsupportedOperationException exc) {
                    JOptionPane.showMessageDialog(null, "Le credenziali non corrispondono a nessun amministratore");
                    login = false;
                }
                if (login) {
                    JOptionPane.showMessageDialog(null, "Login effettuato correttamente");
                    panelAdminOneObj.setLabel(ci.getTotalGain());
                    switchPanel(panelLoginAdminObj.getLoginAdminPanel(), panelAdminOneObj.getPanelAdminOne());
                    panelAdminOneObj.addLabelAmm(ci.getCurrentAdmin().get());
                }
                panelLoginAdminObj.getUsername().setText("");
                panelLoginAdminObj.getPassword().setText("");
            }
        });
        //FAI LOGOUT
        panelAdminOneObj.getBtnLogout().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                ci.logoutAdmin();
                switchPanel(panelAdminOneObj.getPanelAdminOne(), panelBasicObj.getPanelWelcome());
            }
        });
        //TORNA AL PANNELLO DI BENVENUTO
        panelLoginAdminObj.getBtnReturnMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent arg0) {
                switchPanel(panelLoginAdminObj.getLoginAdminPanel(), panelBasicObj.getPanelWelcome());
            }
        });
        //POST LOGIN TORNA AL MENU
        panelAdminOneObj.getBtnRetMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                switchPanel(panelAdminOneObj.getPanelAdminOne(), panelBasicObj.getPanelWelcome());
            }
        });
        //VAI ALLA TABELLA DELLE OPERAZIONI
        panelAdminOneObj.getBtnAllOperation().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                for (final Pair<Integer, String> elem : ci.getAllOperations()) {
                    panelTableObj.addTableRow(elem, ci.getOperationDescription(elem), ci.getOperationDetail(elem), ci.getOperationGain(elem));
                }
                switchPanel(panelAdminOneObj.getPanelAdminOne(), panelTableObj.getPanelTable());
            }
        });
        panelTableObj.getBtnRetMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                switchPanel(panelTableObj.getPanelTable(), panelAdminOneObj.getPanelAdminOne());
                panelTableObj.deleteTable();
            }
        });
        //VAI ALLA TABELLA DI OPERAZIONI PER UTENTE
        panelAdminOneObj.getBtnOperationUser().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                String input;
                input = JOptionPane.showInputDialog("Digita l'username");
                if (input != null) {
                    if (ci.getUserOperations(input).isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Utente non trovato");
                    } else {
                        JOptionPane.showMessageDialog(null, "Utente trovato");
                        for (final Pair<Integer, String> elem : ci.getUserOperations(input)) {
                            panelTableObj.addTableRow(elem, ci.getOperationDescription(elem), ci.getOperationDetail(elem), ci.getOperationGain(elem));
                        }
                        switchPanel(panelAdminOneObj.getPanelAdminOne(), panelTableObj.getPanelTable());
                    }
                }
            }
        });
        //VISUALIZZA OPERAZIONI PER TIPO
        panelAdminOneObj.getBtnOperationType().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent arg0) {
                final List<Object> values = new ArrayList<>();
                for (final Operation op : ci.getOperationTypes()) {
                    values.add(op.getDescription());
                }
                final Object input = JOptionPane.showInputDialog(null, "Scegli l'operazione da visualizzare", "Operazioni", JOptionPane.INFORMATION_MESSAGE, null, values.toArray(), values.get(0));
                if (input != null) {
                    for (final Pair<Integer, String> elem : ci.getTypeOperations(ci.getOperationType(input.toString()))) {
                        panelTableObj.addTableRow(elem, ci.getOperationDescription(elem), ci.getOperationDetail(elem), ci.getOperationGain(elem));
                    }
                    switchPanel(panelAdminOneObj.getPanelAdminOne(), panelTableObj.getPanelTable());
                }
            }
        });
        //VISUALIZZA OPERAZIONI PER TIPO E UTENTE
        panelAdminOneObj.getBtnOperationUserType().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                String input;
                input = JOptionPane.showInputDialog("Digita l'username");
                if (input != null) {
                    if (ci.getUserOperations(input).isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Utente non trovato");
                    } else {
                        final Set<Object> val = new TreeSet<>(new Comparator<Object>() {
                            public int compare(final Object o1, final Object o2) {
                                return o1.toString().compareTo(o2.toString());
                            }
                        });
                        for (final Pair<Integer, String> op : ci.getUserOperations(input)) {
                            if (!val.contains(ci.getOperationDescription(op))) {
                                val.add(ci.getOperationDescription(op));
                            }
                        }
                        final List<Object> values = new ArrayList<>(val);
                        final Object input2 = JOptionPane.showInputDialog(null, "Scegli l'operazione da visualizzare", "Operazioni", JOptionPane.INFORMATION_MESSAGE, null, values.toArray(), values.get(0));
                        if (input2 != null) {
                            for (final Pair<Integer, String> elem : ci.getUserAndTypeOperations(input, ci.getOperationType(input2.toString()))) {
                                panelTableObj.addTableRow(elem, ci.getOperationDescription(elem), ci.getOperationDetail(elem), ci.getOperationGain(elem));
                            }
                            switchPanel(panelAdminOneObj.getPanelAdminOne(), panelTableObj.getPanelTable());
                        }
                    }
                }
            }
        });


        this.setLocationRelativeTo(null);
        this.setTitle("SKICENTER");
        this.setResizable(false);
        this.setSize(FrameSize.WIDTH.getValue(), FrameSize.HEIGHT.getValue());
        this.setLocationByPlatform(true);
        this.getContentPane().add(panelBasicObj.getPanelBase());
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }
    /**
     * main.
     * @param args
     *          args
     * @throws IOException
     *              ioexception
     * 
     */
    public static void main(final String[] args) throws IOException {
        new SkiCenterGUI();
    } 
}



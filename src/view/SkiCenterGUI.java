package view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.io.IOException;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import controller.ControllerImpl;
import controller.interfaces.Controller;
import view.panels.PanelAdminOneImpl;
import view.panels.PanelBaseImpl;
import view.panels.PanelBuyImpl;
import view.panels.PanelLoginAdminImpl;
import view.panels.PanelSkipassImpl;
import view.panels.PanelUserOneImpl;
import view.panels.interfaces.PanelAdminOne;
import view.panels.interfaces.PanelBase;
import view.panels.interfaces.PanelBuy;
import view.panels.interfaces.PanelLoginAdmin;
import view.panels.interfaces.PanelSkipass;
import view.panels.interfaces.PanelUserOne;


public class SkiCenterGUI extends JFrame  {
	
	private static final long serialVersionUID = 1L;
	private final Controller ci = new ControllerImpl();
	private final PanelBase panelsBasicObj = new PanelBaseImpl();
	private final PanelLoginAdmin panelsLoginAdminObj = new PanelLoginAdminImpl();
	private final PanelUserOne panelsUserOneObj = new PanelUserOneImpl();
	private final PanelSkipass panelsSkipassObj = new PanelSkipassImpl();
	private final PanelAdminOne panelsAdminOneObj = new PanelAdminOneImpl();
	private final PanelBuy panelsBuyObj = new PanelBuyImpl();
	
	//cambia i pannelli, rp è il pannello da rimuovere, ap quello da aggiungere
	private void switchPanel(JPanel rp, JPanel ap) {	
		panelsBasicObj.getPanelBase().remove(rp);
		panelsBasicObj.getPanelBase().add(ap);
		ap.setVisible(true);
		rp.setVisible(false);
	}
	 
	public SkiCenterGUI() throws IOException {
		panelsBasicObj.getPanelBase().add(panelsBasicObj.getPanelWelcome());
		panelsBasicObj.getPanelWelcome().setVisible(true);
		
		/////////////////////////////PANNELLI UTENTE ///////////////////////////////
		//VAI AL MENU USER
		panelsBasicObj.getBtnUserPanel().addActionListener(new ActionListener() {	
			public void actionPerformed(ActionEvent arg0) {
				switchPanel(panelsBasicObj.getPanelWelcome(), panelsUserOneObj.getPanelUserOne());
			}
		});
		//TORNA AL PANNELLO WELCOME
		panelsUserOneObj.getBtnTornaMenu().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				switchPanel(panelsUserOneObj.getPanelUserOne(), panelsBasicObj.getPanelWelcome());
			}
		});
		//VAI ALLA PAGINA SKIPASS
		panelsUserOneObj.getBtnSkipass().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				switchPanel(panelsUserOneObj.getPanelUserOne(), panelsSkipassObj.getPanelSkipass());
			}
		});
		//TORNA AL MENU USER
		panelsSkipassObj.getBtnReturnMenu().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				switchPanel(panelsSkipassObj.getPanelSkipass(), panelsUserOneObj.getPanelUserOne());
				
			}
		});
		panelsUserOneObj.getBtnBuy().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				switchPanel(panelsUserOneObj.getPanelUserOne(), panelsBuyObj.getPanelBuy());
			}
		});
		panelsBuyObj.getBtnRetMenu().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				switchPanel(panelsBuyObj.getPanelBuy(), panelsUserOneObj.getPanelUserOne());
			}
		});
		//////////////////////////////////PANNELLI AMMINISTRATORE////////////////////////////////
		//VAI AL PANNELLO DI LOGIN AMMINISTRATORE
		panelsBasicObj.getBtnAdminPanel().addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				switchPanel(panelsBasicObj.getPanelWelcome(), panelsLoginAdminObj.getLoginAdminPanel());
				
			}
		});
		//FA IL LOGIN DELL'AMMINISTRATORE
		panelsLoginAdminObj.getBtnLogin().addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				boolean login=true;
				try{
					ci.loginAdmin(panelsLoginAdminObj.getUsername().getText(), panelsLoginAdminObj.getPassword().getText());
	            } catch (final IllegalArgumentException exc) {
	            	JOptionPane.showMessageDialog(null, "RIPROVA");
	            	login=false;
	            }
				if(login) {
					JOptionPane.showMessageDialog(null, "EFFETTUATO CON SUCCESSO");
					switchPanel(panelsLoginAdminObj.getLoginAdminPanel(), panelsAdminOneObj.getPanelAdminOne());
				}
				panelsLoginAdminObj.getUsername().setText("");
				panelsLoginAdminObj.getPassword().setText("");
			}
		});		
		//TORNA AL PANNELLO DI BENVENUTO
		panelsLoginAdminObj.getBtnReturnMenu().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				switchPanel(panelsLoginAdminObj.getLoginAdminPanel(), panelsBasicObj.getPanelWelcome());	
			}
		});
		//POST LOGIN TORNA AL MENU
		panelsAdminOneObj.getBtnRetMenu().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				switchPanel(panelsAdminOneObj.getPanelAdminOne(), panelsBasicObj.getPanelWelcome());
			}
		});
		//VAI ALLA TABELLA DELLE OPERAZIONI
		panelsAdminOneObj.getBtnAllOperation().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		//VAI ALLA TABELLA DI OPERAZIONI PER UTENTE
		panelsAdminOneObj.getBtnOperationUser().addActionListener(new ActionListener() {
					
			@Override
			public void actionPerformed(ActionEvent e) {
				String input;
				input = JOptionPane.showInputDialog("Digita l'username");
				
				if(ci.getUserOperations(input).isEmpty()){
					JOptionPane.showMessageDialog(null, "RIPROVA");
				}else {
					JOptionPane.showMessageDialog(null, "EFFETTUATO CON SUCCESSO");
					switchPanel(panelsAdminOneObj.getPanelAdminOne(), panelsBasicObj.getPanelWelcome());
				}
			}
		});
		//VISUALIZZA OPERAZIONI PER TIPO
		panelsAdminOneObj.getBtnOperationType().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				//int scelta;
				//JOptionPane.showInputDialog(null, "Scegli l'operazione da visualizzare", "Lettura", JOptionPane.INFORMATION_MESSAGE, null, ci.getOperation(operation), possibleValues[0]);
				
			}
		});


        this.setLocationRelativeTo(null);
        this.setTitle("SKICENTER");
        this.setResizable(false);
        this.setSize(500, 500);
        this.setLocationByPlatform(true);
        
        this.getContentPane().add(panelsBasicObj.getPanelBase());
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setVisible(true);	
		
	}
	
	public static void main(final String[] args) throws IOException {
        new SkiCenterGUI();
    } 
}



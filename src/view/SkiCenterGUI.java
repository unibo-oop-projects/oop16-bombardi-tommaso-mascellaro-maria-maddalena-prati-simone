package view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import controller.ControllerImpl;
import controller.interfaces.Controller;
import model.admin.Pair;
import model.admin.enums.Operation;
import view.panels.FrameSize;
import view.panels.PanelAdminOneImpl;
import view.panels.PanelBaseImpl;
import view.panels.PanelBuyImpl;
import view.panels.PanelCartImpl;
import view.panels.PanelInstructorImpl;
import view.panels.PanelLoginAdminImpl;
import view.panels.PanelRentImpl;
import view.panels.PanelSkipassImpl;
import view.panels.PanelTableImpl;
import view.panels.PanelUserOneImpl;
import view.panels.interfaces.PanelAdminOne;
import view.panels.interfaces.PanelBase;
import view.panels.interfaces.PanelBuy;
import view.panels.interfaces.PanelCart;
import view.panels.interfaces.PanelInstructor;
import view.panels.interfaces.PanelLoginAdmin;
import view.panels.interfaces.PanelRent;
import view.panels.interfaces.PanelSkipass;
import view.panels.interfaces.PanelTable;
import view.panels.interfaces.PanelUserOne;


public class SkiCenterGUI extends JFrame  {
	
	private static final long serialVersionUID = 1L;
	private final Controller ci;
	private final PanelBase panelBasicObj;
	private final PanelLoginAdmin panelLoginAdminObj;
	private final PanelUserOne panelUserOneObj;
	private final PanelSkipass panelSkipassObj;
	private final PanelAdminOne panelAdminOneObj;
	private final PanelBuy panelBuyObj;
	private final PanelRent panelRentObj;
	private final PanelInstructor panelInstructorObj;
	private final PanelTable panelTableObj;
	private final PanelCart panelCartObj;
	
	//cambia i pannelli, rp è il pannello da rimuovere, ap quello da aggiungere
	private void switchPanel(JPanel rp, JPanel ap) {	
		panelBasicObj.getPanelBase().remove(rp);
		panelBasicObj.getPanelBase().add(ap);
		ap.setVisible(true);
		rp.setVisible(false);
	}
	 
	public SkiCenterGUI() throws IOException {
		
		this.ci  = new ControllerImpl();
		this.panelBasicObj = new PanelBaseImpl();
		this.panelLoginAdminObj = new PanelLoginAdminImpl();
		this.panelUserOneObj = new PanelUserOneImpl();
		this.panelSkipassObj = new PanelSkipassImpl();
		this.panelAdminOneObj  = new PanelAdminOneImpl();
		this.panelBuyObj = new PanelBuyImpl();
		this.panelRentObj = new PanelRentImpl();
		this.panelInstructorObj = new PanelInstructorImpl();
		this.panelTableObj = new PanelTableImpl();
		this.panelCartObj = new PanelCartImpl();
		
		panelBasicObj.getPanelBase().add(panelBasicObj.getPanelWelcome());
		panelBasicObj.getPanelWelcome().setVisible(true);
		
		/////////////////////////////PANNELLI UTENTE ///////////////////////////////
		//VAI AL MENU USER
		panelBasicObj.getBtnUserPanel().addActionListener(new ActionListener() {	
			public void actionPerformed(ActionEvent arg0) {
				switchPanel(panelBasicObj.getPanelWelcome(), panelUserOneObj.getPanelUserOne());
			}
		});
		//TORNA AL PANNELLO WELCOME
		panelUserOneObj.getBtnTornaMenu().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				switchPanel(panelUserOneObj.getPanelUserOne(), panelBasicObj.getPanelWelcome());
			}
		});
		//VAI ALLA PAGINA SKIPASS
		panelUserOneObj.getBtnSkipass().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				switchPanel(panelUserOneObj.getPanelUserOne(), panelSkipassObj.getPanelSkipass());
			}
		});
		//TORNA AL MENU USER
		panelSkipassObj.getBtnReturnMenu().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				switchPanel(panelSkipassObj.getPanelSkipass(), panelUserOneObj.getPanelUserOne());
			}
		});
		//VAI ALLA PAGINA DI ACQUISTI
		panelUserOneObj.getBtnBuy().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				switchPanel(panelUserOneObj.getPanelUserOne(), panelBuyObj.getPanelBuy());
			}
		});
		panelBuyObj.getBtnRetMenu().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				switchPanel(panelBuyObj.getPanelBuy(), panelUserOneObj.getPanelUserOne());
			}
		});
		//VAI ALLA PAGINA DI NOLEGGIO
		panelUserOneObj.getBtnRent().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				switchPanel(panelUserOneObj.getPanelUserOne(), panelRentObj.getPanelRent());
			}
		});
		panelRentObj.getBtnReturnMenu().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				switchPanel(panelRentObj.getPanelRent(), panelUserOneObj.getPanelUserOne());
			}
		});
		//VAI ALLA PAGINA DEL MAESTRO
		panelUserOneObj.getBtnInstructor().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				switchPanel(panelUserOneObj.getPanelUserOne(), panelInstructorObj.getPanelInstructor());
			}
		});
		panelInstructorObj.getBtnRetMenu().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				switchPanel(panelInstructorObj.getPanelInstructor(), panelUserOneObj.getPanelUserOne());
			}
		});
		//VAI AL PANNELLO DI DEPOSITO
		panelUserOneObj.getBtnStorage().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				switchPanel(panelUserOneObj.getPanelUserOne(), panelRentObj.getPanelRent());
			}
		});
		panelRentObj.getBtnReturnMenu().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				switchPanel(panelRentObj.getPanelRent(), panelUserOneObj.getPanelUserOne());
			}
		});
		
		//VAI AL CARRELLO
		panelUserOneObj.getBtnCart().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				switchPanel(panelUserOneObj.getPanelUserOne(), panelCartObj.getPanelCart());
			}
		});
		
		panelSkipassObj.getBtnCart().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				switchPanel(panelSkipassObj.getPanelSkipass(), panelCartObj.getPanelCart());
			}
		});
		
		panelRentObj.getBtnCart().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				switchPanel(panelRentObj.getPanelRent(), panelCartObj.getPanelCart());
			}
		});
		
		panelBuyObj.getBtnCart().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				switchPanel(panelBuyObj.getPanelBuy(), panelCartObj.getPanelCart());
			}
		});
		panelInstructorObj.getBtnCart().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				switchPanel(panelInstructorObj.getPanelInstructor(), panelCartObj.getPanelCart());
			}
		});
		
		panelCartObj.getBtnRetMenu().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				switchPanel(panelCartObj.getPanelCart(), panelUserOneObj.getPanelUserOne());
			}
		});
		//////////////////////////////////PANNELLI AMMINISTRATORE////////////////////////////////
		//VAI AL PANNELLO DI LOGIN AMMINISTRATORE
		panelBasicObj.getBtnAdminPanel().addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				switchPanel(panelBasicObj.getPanelWelcome(), panelLoginAdminObj.getLoginAdminPanel());
				
			}
		});
		//FA IL LOGIN DELL'AMMINISTRATORE
		panelLoginAdminObj.getBtnLogin().addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				boolean login=true;
				try{
					ci.loginAdmin(panelLoginAdminObj.getUsername().getText(), panelLoginAdminObj.getPassword().getText());
	            } catch (final IllegalArgumentException exc) {
	            	JOptionPane.showMessageDialog(null, "Username e password devono avere da 5 a 8 caratteri");
	            	login=false;
	            
	            } catch (final UnsupportedOperationException exc) {
	            	JOptionPane.showMessageDialog(null, "Le credenziali non corrispondono a nessun amministratore");
	            	login=false;
	            }
				if(login) {
					JOptionPane.showMessageDialog(null, "Login effettuato correttamente");
					panelAdminOneObj.setLabel(ci.getTotalGain());
					switchPanel(panelLoginAdminObj.getLoginAdminPanel(), panelAdminOneObj.getPanelAdminOne());
				}
				panelLoginAdminObj.getUsername().setText("");
				panelLoginAdminObj.getPassword().setText("");
			}
		});		
		//TORNA AL PANNELLO DI BENVENUTO
		panelLoginAdminObj.getBtnReturnMenu().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				switchPanel(panelLoginAdminObj.getLoginAdminPanel(), panelBasicObj.getPanelWelcome());	
			}
		});
		//POST LOGIN TORNA AL MENU
		panelAdminOneObj.getBtnRetMenu().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				switchPanel(panelAdminOneObj.getPanelAdminOne(), panelBasicObj.getPanelWelcome());
			}
		});
		//VAI ALLA TABELLA DELLE OPERAZIONI
		panelAdminOneObj.getBtnAllOperation().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				for(Pair<Integer, String> elem : ci.getAllOperations()) {
					panelTableObj.addTableRow(elem, ci.getOperationDescription(elem), ci.getOperationDetail(elem), ci.getOperationGain(elem));
				}
				switchPanel(panelAdminOneObj.getPanelAdminOne(), panelTableObj.getPanelTable());
			}
		});
		panelTableObj.getBtnRetMenu().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				switchPanel(panelTableObj.getPanelTable(), panelAdminOneObj.getPanelAdminOne());
				panelTableObj.deleteTable();
			}
		});
		//VAI ALLA TABELLA DI OPERAZIONI PER UTENTE
		panelAdminOneObj.getBtnOperationUser().addActionListener(new ActionListener() {
					
			@Override
			public void actionPerformed(ActionEvent e) {
				String input;
				input = JOptionPane.showInputDialog("Digita l'username");
			
				if(input==null) {
				
				}else{
					if(ci.getUserOperations(input).isEmpty()){
						JOptionPane.showMessageDialog(null, "Utente non trovato");
	
					}else {
						JOptionPane.showMessageDialog(null, "Utente trovato");
						for(Pair<Integer, String> elem : ci.getUserOperations(input)) {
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
			public void actionPerformed(ActionEvent arg0) {
				
				List<Object> values=new ArrayList<>();
			
				for(Operation op : ci.getOperationTypes()) {
					values.add(op.getOperationDescription());
				}
				
				Object input=JOptionPane.showInputDialog(null,"Scegli l'operazione da visualizzare", "Operazioni", JOptionPane.INFORMATION_MESSAGE, null, values.toArray(), values.get(0));

				if(input==null) {
					
				}else{
					for(Pair<Integer, String> elem : ci.getTypeOperations(ci.getOperationType(input.toString()))) {
						panelTableObj.addTableRow(elem, ci.getOperationDescription(elem), ci.getOperationDetail(elem), ci.getOperationGain(elem));
					}
					switchPanel(panelAdminOneObj.getPanelAdminOne(), panelTableObj.getPanelTable());
				}
				
				
			}
		});
		//VISUALIZZA OPERAZIONI PER TIPO E UTENTE
		panelAdminOneObj.getBtnOperationUserType().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				String input;
				input = JOptionPane.showInputDialog("Digita l'username");
			
				if(input==null) {
				
				}else{
					if(ci.getUserOperations(input).isEmpty()){
						JOptionPane.showMessageDialog(null, "Utente non trovato");
	
					}else {
						JOptionPane.showMessageDialog(null, "Utente trovato");
						Set<Object> val=new TreeSet<>(new Comparator<Object>() {
							public int compare(Object o1, Object o2) {
								return o1.toString().compareTo(o2.toString());
							}	
						});
						for(Pair<Integer, String> op : ci.getUserOperations(input)) {
							if(!val.contains(ci.getOperationDescription(op))) val.add(ci.getOperationDescription(op));
						}
						List<Object> values=new ArrayList<>(val);
						Object input2=JOptionPane.showInputDialog(null,"Scegli l'operazione da visualizzare", "Operazioni", JOptionPane.INFORMATION_MESSAGE, null, values.toArray(), values.get(0));

						if(input2!=null) {
							for(Pair<Integer, String> elem : ci.getUserAndTypeOperations(input.toString(), ci.getOperationType(input2.toString()))) {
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
	
	public static void main(final String[] args) throws IOException {
        new SkiCenterGUI();
    } 
}



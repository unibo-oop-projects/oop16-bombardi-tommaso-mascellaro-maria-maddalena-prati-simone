package model.admin;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import model.admin.interfaces.Admin;

public class AdminImpl implements Admin {
	
	private List<Pair<String, String>> admins;
    private final Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> op;

	public AdminImpl() {
		this.admins=new ArrayList<>();
		this.setAdmins();
		this.op=new HashMap<>();
		this.setOperations();
	}
	
	//AUTENTICAZIONE PROPRIETARI
	private void setAdmins() {
		this.admins.add(new Pair<String, String>("MarioRossi78", "Mros7"));
		this.admins.add(new Pair<String, String>("LauraBianchi90", "Lbia9"));
		this.admins.add(new Pair<String, String>("LucaNeri84", "Lner8"));
	}
	public void loginAdmin (String username, String password) {
		System.out.println("Login Effettuato Correttamente");
	}
	public List<Pair<String, String>> getAdmins() {
		return this.admins;
	}
	
	//CONTROLLO VALORI INPUT
	public boolean checkAdmin (String username, String password) {
		if(this.admins.contains(new Pair<String, String>(username, password))) return true;
		else return false;
	}
	
	//VISUALIZZAZIONE ARTICOLI DISPONIBILI
	public Set<Object1> getBuyObjects() {	
		Set<Object1> set = new TreeSet<>(new Comparator<Object1>() {
			public int compare(Object1 o1, Object1 o2) {
				return o1.getObjectDescription().compareTo(o2.getObjectDescription());
			}			
		});
		set.addAll(Arrays.asList(Object1.values()));
		return set;
	}
	public Set<Object2> getRentAndStorageObjects() {
		Set<Object2> set = new TreeSet<>(new Comparator<Object2>() {
			public int compare(Object2 o1, Object2 o2) {
				return o1.getObjectDescription().compareTo(o2.getObjectDescription());
			}			
		});
		set.addAll(Arrays.asList(Object2.values()));
		return set;
	}
	public Set<Instructor> getInstructors() {
		Set<Instructor> set = new TreeSet<>(new Comparator<Instructor>() {
			public int compare(Instructor i1, Instructor i2) {
				if(i1.getDuration()>i2.getDuration()) return 1;
				else if(i1.getDuration()<i2.getDuration()) return -1;				
				else return i1.getInstructorDescription().compareTo(i2.getInstructorDescription());
			}			
		});
		set.addAll(Arrays.asList(Instructor.values()));
		return set;
	}
	public Set<Skipass> getSkipass() {
		Set<Skipass> set = new TreeSet<>(new Comparator<Skipass>() {
			public int compare(Skipass sk1, Skipass sk2) {
				if(sk1.getDuration()>sk2.getDuration()) return 1;
				else if(sk1.getDuration()<sk2.getDuration()) return -1;
				else return 0;
			}			
		});
		set.addAll(Arrays.asList(Skipass.values()));
		return set;
	}
	
	//GESTIONE OPERAZIONI
	private void setOperations() {	
		this.op.put(new Pair<Integer, String>(1, "ciccio"), new Pair<Operation, Pair<Double,Double>>
			(Operation.INSTRUCTOR, new Pair<>(50.00, 2.00)));
		this.op.put(new Pair<Integer, String>(2, "simo"), new Pair<Operation, Pair<Double,Double>>
			(Operation.STORAGE, new Pair<>(32.50, 10.00)));
		this.op.put(new Pair<Integer, String>(3, "mari"), new Pair<Operation, Pair<Double,Double>>
			(Operation.BUY, new Pair<>(150.90, 7.00)));
		this.op.put(new Pair<Integer, String>(4, "antonio"), new Pair<Operation, Pair<Double,Double>>
			(Operation.RENT, new Pair<>(80.00, 15.50)));
		this.op.put(new Pair<Integer, String>(5, "ciccio"), new Pair<Operation, Pair<Double,Double>>
			(Operation.SKIPASS, new Pair<>(160.90, 4.00)));
		this.op.put(new Pair<Integer, String>(6, "ciccio"), new Pair<Operation, Pair<Double,Double>>
			(Operation.INSTRUCTOR, new Pair<>(70.00, 4.00)));
		this.op.put(new Pair<Integer, String>(7, "babbo"), new Pair<Operation, Pair<Double,Double>>
			(Operation.INSTRUCTOR, new Pair<>(65.00, 1.00)));
	}
	private TreeSet<Pair<Integer, String>> createOrderedSet() {
		return new TreeSet<>(new Comparator<Pair<Integer, String>>() {
			public int compare(Pair<Integer, String> p1, Pair<Integer, String> p2) {
				if(p1.getX()>p2.getX()) return 1;
				else if(p1.getX()<p2.getX()) return -1;
				else return 0;
			}
		});
	}
	public Set<Pair<Integer, String>> getOperationsKeys() {
		TreeSet<Pair<Integer, String>> set = createOrderedSet();
        set.addAll(this.op.keySet());
        return set;
	}
	public Set<Pair<Integer, String>> getUserOperations(String user) {
		TreeSet<Pair<Integer, String>> set = createOrderedSet();
        for(Pair<Integer, String> elem : this.op.keySet()) {
        	if(elem.getY().equals(user)) {
        		set.add(elem);
        	}
        }
		return set;
	}
	public Set<Pair<Integer, String>> getTypeOperations(Operation type) {
		TreeSet<Pair<Integer, String>> set = createOrderedSet();
        for(Pair<Integer, String> elem : this.op.keySet()) {
        	if(getOperation(elem).getX().equals(type)) {
        		set.add(elem);
        	}
        }
		return set;        	
	}
	public Set<Pair<Integer, String>> getUserAndTypeOperations(String user, Operation type) {
		TreeSet<Pair<Integer, String>> set = createOrderedSet();
        for(Pair<Integer, String> elem : this.op.keySet()) {
        	if(elem.getY().equals(user)&&getOperation(elem).getX().equals(type)) {
        		set.add(elem);
        	}
        }
		return set;
	}
	public Pair<Operation, Pair<Double, Double>> getOperation(Pair<Integer, String> operation) {
		return this.op.get(operation);
	}
	public String getOperationDetails(Pair<Operation, Pair<Double, Double>> operation) {
		return operation.getX().getValueDescription()+"= "+operation.getY().getY();
	}	
	
	//CALCOLO INCASSI E GUADAGNI
	public Pair<String, String> getTotalRoundedGain() {
		return new Pair<String, String>(round(getTotalGain().getX()), round(getTotalGain().getY()));
	}
	public Pair<String, String> getOperationRoundedGain(Pair<Operation, Pair<Double, Double>> operation) {
		return new Pair<String, String>(round(getOperationGain(operation).getX()), round(getOperationGain(operation).getY()));
	}
	public String round (double num) {
		NumberFormat numForm = NumberFormat.getInstance();
		numForm.setMaximumFractionDigits(2);
		numForm.setMinimumFractionDigits(2);
		return numForm.format(num);
	}
	private Pair<Double, Double> getTotalGain() {
		double gain1=0.00, gain2=0.00;
		for(Pair<Integer, String> oper : getOperationsKeys()) {
			gain1=gain1+getOperationGain(getOperation(oper)).getX();
			gain2=gain2+getOperationGain(getOperation(oper)).getY();
		}
		return new Pair<Double, Double>(gain1, gain2);
	}
	private Pair<Double, Double> getOperationGain(Pair<Operation, Pair<Double, Double>> operation) {
		return operation.getX().getOperationGain(operation.getY());
	}

}

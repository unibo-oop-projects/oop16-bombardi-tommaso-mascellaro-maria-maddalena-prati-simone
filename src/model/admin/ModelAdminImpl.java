package model.admin;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import model.admin.interfaces.ModelAdmin;

public class ModelAdminImpl implements ModelAdmin {
	
	private List<Pair<String, String>> admins;
    private final Map<Pair<Integer, String>, Pair<OperationType, Pair<Double, Double>>> op;

	public ModelAdminImpl() {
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
	public boolean controlUsernameAndPassword(String username, String password) {
		if(this.admins.contains(new Pair<String, String>(username, password))) {
			return true;
		}
		else return false;
	}
	public List<Pair<String, String>> getAdmins() {
		return this.admins;
	}
	
	//GESTIONE OPERAZIONI
	private void setOperations() {	
		this.op.put(new Pair<Integer, String>(1, "ciccio"), new Pair<OperationType, Pair<Double,Double>>
			(OperationType.INSTRUCTOR, new Pair<>(50.00, 2.00)));
		this.op.put(new Pair<Integer, String>(2, "simo"), new Pair<OperationType, Pair<Double,Double>>
			(OperationType.STORAGE, new Pair<>(32.50, 10.00)));
		this.op.put(new Pair<Integer, String>(3, "mari"), new Pair<OperationType, Pair<Double,Double>>
			(OperationType.BUY, new Pair<>(150.90, 7.00)));
		this.op.put(new Pair<Integer, String>(4, "antonio"), new Pair<OperationType, Pair<Double,Double>>
			(OperationType.RENT, new Pair<>(80.00, 15.50)));
		this.op.put(new Pair<Integer, String>(5, "ciccio"), new Pair<OperationType, Pair<Double,Double>>
			(OperationType.SKIPASS, new Pair<>(160.90, 4.00)));
		this.op.put(new Pair<Integer, String>(6, "ciccio"), new Pair<OperationType, Pair<Double,Double>>
			(OperationType.INSTRUCTOR, new Pair<>(70.00, 4.00)));
		this.op.put(new Pair<Integer, String>(7, "babbo"), new Pair<OperationType, Pair<Double,Double>>
			(OperationType.INSTRUCTOR, new Pair<>(65.00, 1.00)));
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
	public Set<Pair<Integer, String>> getTypeOperations(OperationType type) {
		TreeSet<Pair<Integer, String>> set = createOrderedSet();
        for(Pair<Integer, String> elem : this.op.keySet()) {
        	if(getOperation(elem).getX().equals(type)) {
        		set.add(elem);
        	}
        }
		return set;        	
	}
	public Set<Pair<Integer, String>> getUserAndTypeOperations(String user, OperationType type) {
		TreeSet<Pair<Integer, String>> set = createOrderedSet();
        for(Pair<Integer, String> elem : this.op.keySet()) {
        	if(elem.getY().equals(user)&&getOperation(elem).getX().equals(type)) {
        		set.add(elem);
        	}
        }
		return set;
	}
	public Pair<OperationType, Pair<Double, Double>> getOperation(Pair<Integer, String> operation) {
		return this.op.get(operation);
	}
	public String getOperationDetails(Pair<OperationType, Pair<Double, Double>> operation) {
		return operation.getX().getValueDescription()+"= "+operation.getY().getY();
	}	
	
	//CALCOLO INCASSI E GUADAGNI
	public Pair<String, String> getTotalRoundedGain() {
		return roundGain(getTotalGain());
	}
	public Pair<String, String> getOperationRoundedGain(Pair<OperationType, Pair<Double, Double>> operation) {
		return roundGain(getOperationGain(operation));
	}
	private Pair<String, String> roundGain(Pair<Double, Double> gain) {
		NumberFormat numForm = NumberFormat.getInstance();
		numForm.setMaximumFractionDigits(2);
		numForm.setMinimumFractionDigits(2);
		return new Pair<String, String>(numForm.format(gain.getX()), numForm.format(gain.getY()));
	}
	private Pair<Double, Double> getTotalGain() {
		double gain1=0.00, gain2=0.00;
		for(Pair<Integer, String> oper : getOperationsKeys()) {
			gain1=gain1+getOperationGain(getOperation(oper)).getX();
			gain2=gain2+getOperationGain(getOperation(oper)).getY();
		}
		return new Pair<Double, Double>(gain1, gain2);
	}
	private Pair<Double, Double> getOperationGain(Pair<OperationType, Pair<Double, Double>> operation) {
		switch (operation.getX()) {
			case BUY:			return new Pair<Double, Double>(getOperationCost(operation), getBuyGain(operation.getY()));
			case RENT:			return new Pair<Double, Double>(getOperationCost(operation), getRentGain(operation.getY()));
			case INSTRUCTOR:	return new Pair<Double, Double>(getOperationCost(operation), getInstructorGain(operation.getY()));
			case SKIPASS:		return new Pair<Double, Double>(getOperationCost(operation), getSkipassGain(operation.getY()));
			default:			return new Pair<Double, Double>(getOperationCost(operation), getStorageGain(operation.getY()));
		}
	}
	private double getOperationCost(Pair<OperationType, Pair<Double, Double>> operation) {
		return operation.getY().getX();
	}
	private double getBuyGain(Pair<Double, Double> oper) {
		double gainRate=0.65;
		return oper.getX()*gainRate;
	}
	private double getRentGain(Pair<Double, Double> oper) {
		double maintenanceCost = oper.getY()/3 ;
		return oper.getX()-maintenanceCost;
	}
	private double getInstructorGain(Pair<Double, Double> oper) {
		double instructorHourPay=15.00;
		return oper.getX()-(instructorHourPay*oper.getY());
	}
	private double getSkipassGain(Pair<Double, Double> oper) {
		return oper.getX();
	}
	private double getStorageGain(Pair<Double, Double> oper) {
		return oper.getX();
	}



}

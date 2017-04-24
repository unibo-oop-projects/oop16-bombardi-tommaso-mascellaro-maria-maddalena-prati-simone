package model.admin;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import controller.ControllerImpl;
import controller.interfaces.Controller;
import model.admin.enums.Instructor;
import model.admin.enums.Object1;
import model.admin.enums.Object2;
import model.admin.enums.Operation;
import model.admin.enums.Season;
import model.admin.enums.Skipass;
import model.admin.interfaces.Admin;

public class AdminImpl implements Admin {
	
	private final List<Pair<String, String>> admins;
	private final Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> operations;

	public AdminImpl() {
		Demo dm=new Demo();
		this.admins=new ArrayList<>(dm.demoAdmins());
		this.operations=new HashMap<>(dm.demoOperations());
	}
	
	//AUTENTICAZIONE PROPRIETARI
	public List<Pair<String, String>> getAdmins() {
		return this.admins;
	}
	public void loginAdmin (String username, String password) {
		if(this.checkAdmin(username, password)) ;
		else throw new UnsupportedOperationException();
	}
	private boolean checkAdmin (String username, String password) {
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
	public Set<Season> getSeasons() {
		Set<Season> set = new TreeSet<>(new Comparator<Season>() {
			public int compare (Season s1, Season s2) {
				if(s1.getSeasonRate()<s2.getSeasonRate()) return 1;
				else if(s1.getSeasonRate()>s2.getSeasonRate()) return -1;
				else return 0;
			}
		});
		set.addAll(Arrays.asList(Season.values()));
		return set;
	}
	public Set<Operation> getOperationTypes() {
		Set<Operation> set = new TreeSet<>(new Comparator<Operation>() {
			public int compare (Operation t1, Operation t2) {
				return t1.getOperationDescription().compareTo(t2.getOperationDescription());
			}
		});
		set.addAll(Arrays.asList(Operation.values()));
		return set;
	}
	public Object1 getBuyObject(String image) {
		Object1 obj=null;
		for(Object1 elem : this.getBuyObjects()) {
			if(elem.getObjectImage().equals(admins)) obj=elem;
		}
		return obj;
	}
	public Object2 getRentAndStorageObject(String image) {
		Object2 obj=null;
		for(Object2 elem : this.getRentAndStorageObjects()) {
			if(elem.getObjectImage().equals(image)) obj=elem;
		}
		return obj;
	}
	public Instructor getInstructor(String description) {
		Instructor inst=null;
		for(Instructor elem : this.getInstructors()) {
			if(elem.getInstructorDescription().equals(description)) inst=elem;
		}
		return inst;
	}
	public Skipass getSkipass(String description) {
		Skipass sk=null;
		for(Skipass elem : this.getSkipass()) {
			if(elem.getSkipassDescription().equals(description)) sk=elem;
		}
		return sk;
	}
	public Season getSeason(String detail) {
		Season seas=null;
		for(Season elem : this.getSeasons()) {
			if(elem.getSeasonDetail().equals(detail)) seas=elem;
		}
		return seas;
	}
	public Operation getOperationType(String description) {
		Operation type=null;
		for(Operation elem : this.getOperationTypes()) {
			if(elem.getOperationDescription().equals(description)) type=elem;
		}
		return type;
	}
	
	//CALCOLO PREZZO
	public double getBuyPrice(Object1 obj, int numObj) {
		return obj.getObjectBuyPrice(numObj);
	}
	public double getRentPrice(Object2 obj, int numObj, int numDays, Season season) {
		return obj.getObjectRentPrice(numObj, numDays, season);
	}
	public double getInstructorPrice(Instructor inst, int numSkiers, Season season) {
		return inst.getInstructorPrice(numSkiers, season);
	}
	public double getSkipassPrice(Skipass skip, int numObj, Season season) {
		return skip.getSkipassPrice(numObj, season);
	}
	public double getStoragePrice(Object2 obj, int numObj, int numDays) {
		return obj.getObjectStoragePrice(numObj, numDays);
	}
	
	//MEMORIZZAZIONE OPERAZIONI
	private void updateOperations() {
		Controller ci=new ControllerImpl();	
		HashSet<Pair<Integer, String>> op=new HashSet<>();
		try {
			op.addAll(ci.readOperations().keySet());
		} catch(UnsupportedOperationException exc) {}
		for(Pair<Integer, String> elem : op) {
			if(!this.operations.keySet().contains(elem)) this.operations.put(elem, ci.readOperations().get(elem));
		}
	}
	public void addOperations(Map<Integer, Pair<Operation, Pair<Double, Double>>> operations, String username) {
		this.updateOperations();
		for(Integer elem : operations.keySet()) {
			this.operations.put(new Pair<Integer, String>(elem, username), operations.get(elem));
		}
	}
	public Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> getOperations() {
		this.updateOperations();
		return this.operations;
	}
	
	//GESTIONE OPERAZIONI
    public Set<Pair<Integer, String>> getAllOperations() {
		TreeSet<Pair<Integer, String>> set = createOrderedSet();
        set.addAll(this.getOperations().keySet());
        return set;
	}
	public Set<Pair<Integer, String>> getUserOperations(String user) {
		TreeSet<Pair<Integer, String>> set = createOrderedSet();
        for(Pair<Integer, String> elem : this.getOperations().keySet()) {
        	if(elem.getY().equals(user)) set.add(elem);
        }
		return set;
	}
	public Set<Pair<Integer, String>> getTypeOperations(Operation type) {
		TreeSet<Pair<Integer, String>> set = createOrderedSet();
        for(Pair<Integer, String> elem : this.getOperations().keySet()) {
        	if(this.getOperations().get(elem).getX().equals(type)) set.add(elem);
        }
		return set;        	
	}
	public Set<Pair<Integer, String>> getUserAndTypeOperations(String user, Operation type) {
		TreeSet<Pair<Integer, String>> set = createOrderedSet();
        for(Pair<Integer, String> elem : this.getOperations().keySet()) {
        	if(elem.getY().equals(user)&&this.getOperations().get(elem).getX().equals(type)) set.add(elem);
        }
		return set;
	}
	public String getOperationDescription(Pair<Integer, String> operation) {
		return this.getOperations().get(operation).getX().getOperationDescription();
	}
	public String getOperationDetail(Pair<Integer, String> operation) {
		return this.getOperations().get(operation).getX().getValueDescription()+"= "+this.getOperations().get(operation).getY().getY();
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
	
	//CALCOLO INCASSI E GUADAGNI
	public String round (double num) {
		NumberFormat numForm = NumberFormat.getInstance();
		numForm.setMaximumFractionDigits(2);
		numForm.setMinimumFractionDigits(2);
		return numForm.format(num);
	}
	public Pair<String, String> getTotalRoundedGain() {
		return new Pair<String, String>(round(getTotalGain().getX())+" €", round(getTotalGain().getY())+" €");
	}
	public Pair<String, String> getOperationRoundedGain(Pair<Integer, String> operation) {
		return new Pair<String, String>(round(getOperationGain(operation).getX())+" €", round(getOperationGain(operation).getY())+" €");
	}
	private Pair<Double, Double> getTotalGain() {
		double gain1=0.00, gain2=0.00;
		for(Pair<Integer, String> oper : getAllOperations()) {
			gain1=gain1+this.getOperationGain(oper).getX();
			gain2=gain2+this.getOperationGain(oper).getY();
		}
		return new Pair<Double, Double>(gain1, gain2);
	}
	private Pair<Double, Double> getOperationGain(Pair<Integer, String> operation) {
		return this.getOperations().get(operation).getX().getOperationGain(this.getOperations().get(operation).getY());
	}

}

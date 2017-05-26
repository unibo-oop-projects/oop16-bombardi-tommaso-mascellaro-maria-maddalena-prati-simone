package model.admin;

import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;

import model.admin.enums.Instructor;
import model.admin.enums.Object1;
import model.admin.enums.Object2;
import model.admin.enums.Operation;
import model.admin.enums.Season;
import model.admin.enums.Skipass;
import model.admin.interfaces.AdminLogin;
import model.admin.interfaces.Management;
import model.admin.interfaces.Store;

/**
 * Class with administrator model implementation.
 */
public class Admin extends Demo implements AdminLogin, Management, Store {

    private Optional<Pair<String, String>> currentAdmin;
    private final Map<Pair<String, String>, Pair<String, String>> admins;
    private final Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> operations;
    private final Comparator<Pair<Integer, String>> opComp;

    /**
     * Constructor for administrator model implementation.
     */
    public Admin() {
        super();
        this.currentAdmin = Optional.empty();
        this.admins = new HashMap<>(this.demoAdmins());
        this.operations = new HashMap<>(this.demoOperations());
        this.opComp =  new Comparator<Pair<Integer, String>>() {
            public int compare(final Pair<Integer, String> p1, final Pair<Integer, String> p2) {
                return Integer.compare(p1.getX(), p2.getX());
            }
        };
    }


    @Override
    public void loginAdmin(final String username, final String password) {
        if (this.admins.keySet().contains(new Pair<String, String>(username, password))) {
            this.currentAdmin = Optional.of(new Pair<String, String>(username, password));
        } else {
            throw new UnsupportedOperationException();
        }
    }
    @Override
    public void logoutAdmin() {
        this.currentAdmin = Optional.empty();
    }
    @Override
    public Optional<String> getCurrentAdmin() {
        if (this.currentAdmin.isPresent()) {
            return Optional.of(this.admins.get(this.currentAdmin.get()).getX() 
                    + " " + this.admins.get(this.currentAdmin.get()).getY());
        } else {
            return Optional.empty();
        }
    }


    @Override
    public Set<Object1> getBuyObjects() {
        final Set<Object1> set = new TreeSet<>(new Comparator<Object1>() {
            public int compare(final Object1 o1, final Object1 o2) {
                return o1.getDescription().compareTo(o2.getDescription());
            }
        });
        set.addAll(Arrays.asList(Object1.values()));
        return set;
    }
    @Override
    public Set<Object2> getRentAndStorageObjects() {
        final Set<Object2> set = new TreeSet<>(new Comparator<Object2>() {
            public int compare(final Object2 o1, final Object2 o2) {
                return o1.getDescription().compareTo(o2.getDescription());
            }
        });
        set.addAll(Arrays.asList(Object2.values()));
        return set;
    }
    @Override
    public Set<Instructor> getInstructors() {
        final Set<Instructor> set = new TreeSet<>(new Comparator<Instructor>() {
            public int compare(final Instructor i1, final Instructor i2) {
                return Double.compare(i1.getDuration(), i2.getDuration());
            }
        });
        set.addAll(Arrays.asList(Instructor.values()));
        return set;
    }
    @Override
    public Set<Skipass> getSkipass() {
        final Set<Skipass> set = new TreeSet<>(new Comparator<Skipass>() {
            public int compare(final Skipass sk1, final Skipass sk2) {
                return Double.compare(sk1.getDuration(), sk2.getDuration());
            }
        });
        set.addAll(Arrays.asList(Skipass.values()));
        return set;
    }
    @Override
    public Set<Season> getSeasons() {
        final Set<Season> set = new TreeSet<>(new Comparator<Season>() {
            public int compare(final Season s1, final Season s2) {
                return Double.compare(s2.getRate(), s1.getRate());
            }
        });
        set.addAll(Arrays.asList(Season.values()));
        return set;
    }
    @Override
    public Set<Operation> getOperationTypes() {
        final Set<Operation> set = new TreeSet<>(new Comparator<Operation>() {
            public int compare(final Operation t1, final Operation t2) {
                return t1.getDescription().compareTo(t2.getDescription());
            }
        });
        set.addAll(Arrays.asList(Operation.values()));
        return set;
    }


    @Override
    public Instructor getInstructor(final String description) {
        for (final Instructor elem : this.getInstructors()) {
            if (elem.getDescription().equals(description)) {
                return elem;
            }
        }
        throw new IllegalArgumentException();
    }
    @Override
    public Skipass getSkipass(final String description) {
        for (final Skipass elem : this.getSkipass()) {
            if (elem.getDescription().equals(description)) {
                return elem;
            }
        }
        throw new IllegalArgumentException();
    }
    @Override
    public Season getSeason(final String period) {
        for (final Season elem : this.getSeasons()) {
            if (elem.getPeriod().equals(period)) {
                return elem;
            }
        }
        throw new IllegalArgumentException();
    }
    @Override
    public Operation getOperationType(final String description) {
        for (final Operation elem : this.getOperationTypes()) {
            if (elem.getDescription().equals(description)) {
                return elem;
            }
        }
        throw new IllegalArgumentException();
    }


    @Override
    public String getBuyPrice(final Object1 obj, final int numObj) {
        return this.round(obj.getBuyPrice(numObj));
    }
    @Override
    public String getRentPrice(final Object2 obj, final int numObj, final int numDays, final Season season) {
        return this.round(obj.getRentPrice(numObj, numDays, season));
    }
    @Override
    public String getInstructorPrice(final Instructor inst, final int numSkiers, final Season season) {
        return this.round(inst.getPrice(numSkiers, season));
    }
    @Override
    public String getSkipassPrice(final Skipass skip, final int numObj, final Season season) {
        return this.round(skip.getPrice(numObj, season));
    }
    @Override
    public String getStoragePrice(final Object2 obj, final int numObj, final int numDays) {
        return this.round(obj.getStoragePrice(numObj, numDays));
    }


    @Override
    public Set<Pair<Integer, String>> getAllOperations() {
        final TreeSet<Pair<Integer, String>> set = new TreeSet<>(this.opComp);
        set.addAll(this.getOperations().keySet());
        return set;
    }
    @Override
    public Set<Pair<Integer, String>> getUserOperations(final String user) {
        final TreeSet<Pair<Integer, String>> set = new TreeSet<>(this.opComp);
        for (final Pair<Integer, String> elem : this.getOperations().keySet()) {
            if (elem.getY().equals(user)) {
                set.add(elem);
            }
        }
        return set;
    }
    @Override
    public Set<Pair<Integer, String>> getTypeOperations(final Operation type) {
        final TreeSet<Pair<Integer, String>> set = new TreeSet<>(this.opComp);
        for (final Pair<Integer, String> elem : this.getOperations().keySet()) {
            if (this.getOperations().get(elem).getX().equals(type)) {
                set.add(elem);
            }
        }
        return set;
    }
    @Override
    public Set<Pair<Integer, String>> getUserAndTypeOperations(final String user, final Operation type) {
        final TreeSet<Pair<Integer, String>> set = new TreeSet<>(this.opComp);
        for (final Pair<Integer, String> elem : this.getOperations().keySet()) {
            if (elem.getY().equals(user) && this.getOperations().get(elem).getX().equals(type)) {
                set.add(elem);
            }
        }
        return set;
    }


    @Override
    public String getOperationDescription(final Pair<Integer, String> operation) {
        if (this.getOperations().containsKey(operation)) {
            return this.getOperations().get(operation).getX().getDescription();
        } else {
            throw new IllegalArgumentException();
        }
    }
    @Override
    public String getOperationDetail(final Pair<Integer, String> operation) {
        if (this.getOperations().containsKey(operation)) {
            return this.getOperations().get(operation).getX().getValueDescription() 
                    + "= " + this.getOperations().get(operation).getY().getY();
        } else {
            throw new IllegalArgumentException();
        }
    }
    @Override
    public Pair<String, String> getOperationRoundedGain(final Pair<Integer, String> operation) {
        return this.round(this.getOperationGain(operation));
    }
    private Pair<Double, Double> getOperationGain(final Pair<Integer, String> operation) {
        if (this.getOperations().containsKey(operation)) {
            return this.getOperations().get(operation).getX().getGain(this.getOperations().get(operation).getY());
        } else {
            throw new IllegalArgumentException();
        }
    }
    @Override
    public Pair<String, String> getTotalGain() {
        double gain1 = 0.00, gain2 = 0.00;
        for (final Pair<Integer, String> oper : getAllOperations()) {
            gain1 = gain1 + this.getOperationGain(oper).getX();
            gain2 = gain2 + this.getOperationGain(oper).getY();
        }
        return this.round(new Pair<Double, Double>(gain1, gain2));
    }
    private String round(final double value) {
        final NumberFormat numForm = NumberFormat.getInstance();
        numForm.setMaximumFractionDigits(2);
        numForm.setMinimumFractionDigits(2);
        return numForm.format(value);
    }
    private Pair<String, String> round(final Pair<Double, Double> value) {
        return new Pair<String, String>(this.round(value.getX()), this.round(value.getY()));
    }


    @Override
    public void addOperations(final Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> oper) {
        for (final Pair<Integer, String> elem : oper.keySet()) {
            if (!this.getAllOperations().contains(elem)) {
                this.operations.put(elem, oper.get(elem));
            }
        }
    }
    @Override
    public void resetOperations() {
        this.operations.clear();
        this.operations.putAll(this.demoOperations());
    }
    @Override
    public Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> getOperations() {
        return this.operations;
    }

}

package controller;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import controller.interfaces.Controller;
import model.admin.AdminImpl;
import model.admin.Pair;
import model.admin.enums.Instructor;
import model.admin.enums.Object1;
import model.admin.enums.Object2;
import model.admin.enums.Operation;
import model.admin.enums.Season;
import model.admin.enums.Skipass;
import model.admin.interfaces.Admin;
import model.user.UserImpl;
import model.user.interfaces.User;

/**
 * Controller implementation.
 */
public class ControllerImpl extends UtilitiesImpl implements Controller {

    private final Admin ma;
    private final User mu;
    private final String dir;
    private final File directory;
    private final File fileUsers;
    private final File fileOperations;

    /**
     * Constructor for controller implementation.
     */
    public ControllerImpl() {
        this.ma = new AdminImpl();
        this.mu = new UserImpl();
        this.dir = System.getProperty("user.home") + System.getProperty("file.separator") + "SkiCenter DB";
        this.directory = new File(dir);
        this.fileUsers = new File(this.dir + System.getProperty("file.separator") + "fileUsers.dat");
        this.fileOperations = new File(this.dir + System.getProperty("file.separator") + "fileOperations.dat");
        this.createFolderAndFiles();
        this.addFileOperations();
        this.addFileUsers();
    }

    //APERTURA APPLICAZIONE
    private void createFolderAndFiles() {
        try {
            this.createDir(this.directory);
        } catch (IllegalStateException exc) {
            System.err.println("SkiCenter DB Directory Non Creata Correttamente");
        }
        try {
            this.createFile(this.fileUsers);
        } catch (IllegalStateException exc) {
            System.err.println("Users File Non Creato Correttamente");
        }
        try {
            this.createFile(this.fileOperations);
        } catch (IllegalStateException exc) {
            System.err.println("Operations File Non Creato Correttamente");
        }
    }
    private void addFileOperations() {
        Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> op;
        try {
            op = new HashMap<>(this.readOperations());
        } catch (UnsupportedOperationException exc) {
            op = new HashMap<>();
        }
        this.ma.addOperations(op);
    }
    private void addFileUsers() {
        Map<Pair<String, String>, Pair<String, String>> us;
        try {
            us = new HashMap<>(this.readUsers());
        } catch (UnsupportedOperationException exc) {
            us = new HashMap<>();
        }
        this.mu.addUsers(us);
    }

    //AUTENTICAZIONE UTENTI E PROPRIETARI
    @Override
    public void loginAdmin(final String username, final String password) {
        if (this.checkUsers(username).isPresent() && this.checkUsers(password).isPresent()) {
            this.ma.loginAdmin(username, password);
        } else {
            throw new IllegalArgumentException();
        }
    }
    @Override
    public void logoutAdmin() {
        this.ma.logoutAdmin();
    }
    @Override
    public Optional<String> getCurrentAdmin() {
        return this.ma.getCurrentAdmin();
    }
    @Override
    public void loginUser(final String username, final String password) {
        if (this.checkUsers(username).isPresent() && this.checkUsers(password).isPresent()) {
            this.mu.checkLogin(username, password);
        } else {
            throw new IllegalArgumentException();
        }
    }
    @Override
    public void logoutUser() {
        this.mu.logout();
    }
    @Override
    public Optional<String> getCurrentUser() {
        return this.mu.getLoggedUserName();
    }

    //VISUALIZZAZIONE ARTICOLI DISPONIBILI
    @Override
    public Set<Object1> getBuyObjects() {
        return ma.getBuyObjects();
    }
    @Override
    public Set<Object2> getRentAndStorageObjects() {
        return ma.getRentAndStorageObjects();
    }
    @Override
    public Set<Instructor> getInstructors() {
        return ma.getInstructors();
    }
    @Override
    public Set<Skipass> getSkipass() {
        return ma.getSkipass();
    }
    @Override
    public Set<Season> getSeasons() {
        return ma.getSeasons();
    }
    @Override
    public Set<Operation> getOperationTypes() {
        return ma.getOperationTypes();
    }
    @Override
    public Instructor getInstructor(final String description) {
        return ma.getInstructor(description);
    }
    @Override
    public Skipass getSkipass(final String description) {
        return ma.getSkipass(description);
    }
    @Override
    public Season getSeason(final String detail) {
        return ma.getSeason(detail);
    }
    @Override
    public Operation getOperationType(final String description) {
        return ma.getOperationType(description);
    }

    //CALCOLO PREZZO OPERAZIONE
    @Override
    public String getBuyPrice(final Object1 obj, final String numObj) {
        if (this.checkObjects(numObj).isPresent()) {
            return ma.round(ma.getBuyPrice(obj, this.checkObjects(numObj).get())) + " €";
        } else {
            throw new IllegalArgumentException();
        }
    }
    @Override
    public String getRentPrice(final Object2 obj, final String numObj, final String numDays, final Season season) {
        if (this.checkObjects(numObj).isPresent() && this.checkDays(numDays).isPresent()) {
            return ma.round(ma.getRentPrice(obj, this.checkObjects(numObj).get(), this.checkDays(numDays).get(), season)) + " €";
        } else {
            throw new IllegalArgumentException();
        }
    }
    @Override
    public String getInstructorPrice(final Instructor inst, final String numSkiers, final Season season) {
        if (this.checkStudents(numSkiers).isPresent()) {
            return ma.round(ma.getInstructorPrice(inst, this.checkStudents(numSkiers).get(), season)) + " €";
        } else {
            throw new IllegalArgumentException();
        }
    }
    @Override
    public String getSkipassPrice(final Skipass skip, final String numObj, final Season season) {
        if (this.checkObjects(numObj).isPresent()) {
            return ma.round(ma.getSkipassPrice(skip, this.checkObjects(numObj).get(), season)) + " €";
        } else {
            throw new IllegalArgumentException();
        }
    }
    @Override
    public String getStoragePrice(final Object2 obj, final String numObj, final String numDays) {
        if (this.checkObjects(numObj).isPresent() && this.checkDays(numDays).isPresent()) {
            return ma.round(ma.getStoragePrice(obj, this.checkObjects(numObj).get(), this.checkDays(numDays).get())) + " €";
        } else {
            throw new IllegalArgumentException();
        }
    }

    //AGGIUNTA ARTICOLI E SERVIZI AL CARRELLO
    @Override
    public void addBuyObject(final Object1 obj, final String numObj) {
        if (this.checkObjects(numObj).isPresent()) {
            this.mu.buyProduct(this.checkObjects(numObj).get(), obj);
        } else {
            throw new IllegalArgumentException();
        }
    }
    @Override
    public void addRentObject(final Object2 obj, final String numObj, final String numDays, final Season season) {
        if (this.checkObjects(numObj).isPresent() && this.checkDays(numDays).isPresent()) {
            this.mu.rentProduct(this.checkObjects(numObj).get(), obj, this.checkDays(numDays).get(), season);
        } else {
            throw new IllegalArgumentException();
        }
    }
    @Override
    public void addInstructor(final Instructor type, final String numStudents, final Season season) {
        if (this.checkStudents(numStudents).isPresent()) {
            this.mu.bookLesson(this.checkStudents(numStudents).get(), season, type);
        } else {
            throw new IllegalArgumentException();
        }
    }
    @Override
    public void addSkipass(final Skipass type, final String numObj, final Season season) {
        if (this.checkObjects(numObj).isPresent()) {
            this.mu.buySkiPass(this.checkObjects(numObj).get(), type, season);
        } else {
            throw new IllegalArgumentException();
        }
    }
    @Override
    public void addStorage(final Object2 obj, final String numObj, final String numDays) {
        if (this.checkObjects(numObj).isPresent() && this.checkDays(numDays).isPresent()) {
            this.mu.depositProduct(this.checkObjects(numObj).get(), this.checkDays(numDays).get(), obj);
        } else {
            throw new IllegalArgumentException();
        }
    }

    //GESTIONE E VISUALIZZAZIONE DEL CARRELLO
    @Override
    public Map<Integer, Pair<String, Pair<String, String>>> getCart() {
        Map<Integer, Pair<String, Pair<String, String>>> cart = new HashMap<>();
        for (int num : this.mu.getCartDetails().keySet()) {
            cart.put(num, new Pair<String, Pair<String, String>>(this.mu.getCartDetails().get(num).getX() + " €",
                    this.mu.getCartDetails().get(num).getY()));
        }
        return this.mu.getCartDetails();
    }
    @Override
    public String getCartPrice() {
        return this.mu.getCartTotalPrice() + " €";
    }
    @Override
    public void removeOperation(final String index) {
        if (this.checkIndex(index).isPresent()) {
            this.mu.removeFromCart(this.checkIndex(index).get());
        } else {
            throw new IllegalArgumentException();
        }
    }
    @Override
    public void removeAllOperations() {
        this.mu.emptyCart();
    }
    @Override
    public void pay(final String owner, final String number, final String date, final String cvc) {
        if (this.checkName(owner).isPresent() && this.checkCardNumber(number).isPresent() 
                && this.checkCardDate(date).isPresent() && this.checkCardCvc(cvc).isPresent()) {
            this.mu.checkPayment(number, date);
        } else {
            throw new IllegalArgumentException();
        }
    }

    //MEMORIZZAZIONE OPERAZIONI E UTENTI
    @SuppressWarnings("unchecked")
    private Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> readOperations() {
        if (this.readFile(this.fileOperations).isPresent()) {
            return (Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>>) this.readFile(this.fileOperations).get();
        } else {
            throw new UnsupportedOperationException();
        }
    }
    @Override
    public void completeOperations() {
        this.ma.addOperations(this.mu.checkout(this.getAllOperations().size()));
        if (!this.writeFile(this.ma.getOperations(), this.fileOperations).isPresent()) {
            throw new UnsupportedOperationException();
        }
    }
    @SuppressWarnings("unchecked")
    private Map<Pair<String, String>, Pair<String, String>> readUsers() {
        if (this.readFile(this.fileUsers).isPresent()) {
            return (Map<Pair<String, String>, Pair<String, String>>) this.readFile(this.fileUsers).get();
        } else {
            throw new UnsupportedOperationException();
        }
    }
    @Override
    public void registerUser(final String username, final String password, final String name, final String surname) {
        if (this.checkName(name).isPresent() && this.checkName(surname).isPresent()
                && this.checkUsers(username).isPresent() && this.checkUsers(password).isPresent()) {
            this.mu.register(username, password, name, surname);
            if (!this.writeFile(this.mu.getUsers(), this.fileUsers).isPresent()) {
                throw new UnsupportedOperationException();
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    //SALDO NEGOZIO E GESTIONE OPERAZIONI
    @Override
    public Set<Pair<Integer, String>> getAllOperations() {
        return ma.getAllOperations();
    }
    @Override
    public Set<Pair<Integer, String>> getUserOperations(final String user) {
        return ma.getUserOperations(user);
    }
    @Override
    public Set<Pair<Integer, String>> getTypeOperations(final Operation type) {
        return ma.getTypeOperations(type);
    }
    @Override
    public Set<Pair<Integer, String>> getUserAndTypeOperations(final String user, final Operation type) {
        return ma.getUserAndTypeOperations(user, type);
    }
    @Override
    public String getOperationDescription(final Pair<Integer, String> operation) {
        return ma.getOperationDescription(operation);
    }
    @Override
    public String getOperationDetail(final Pair<Integer, String> operation) {
        return ma.getOperationDetail(operation);
    }
    @Override
    public Pair<String, String> getOperationGain(final Pair<Integer, String> operation) {
        return ma.getOperationRoundedGain(operation);
    }
    @Override
    public Pair<String, String> getTotalGain() {
        return ma.getTotalRoundedGain();
    }

}

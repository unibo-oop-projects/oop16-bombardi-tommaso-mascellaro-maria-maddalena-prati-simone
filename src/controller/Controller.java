package controller;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import controller.interfaces.ControllerIn;
import controller.interfaces.ControllerOut;
import model.admin.AdminImpl;
import model.admin.Pair;
import model.admin.interfaces.Admin;
import model.admin.products.Instructor;
import model.admin.products.Object1;
import model.admin.products.Object2;
import model.admin.products.Season;
import model.admin.products.Skipass;
import model.operations.Operation;
import model.user.UserImpl;
import model.user.interfaces.User;

/**
 * Class with controller implementation.
 */
public final class Controller extends Utilities implements ControllerIn, ControllerOut {

    private static final String DIR = System.getProperty("user.home") + System.getProperty("file.separator") + "SkiCenter DB";
    private static final Controller SINGLETON = new Controller();
    private final Admin ma;
    private final User mu;
    private final File directory;
    private final File fileUsers;
    private final File fileOperations;

    /**
     * Constructor for controller implementation.
     */
    private Controller() {
        super();
        this.ma = new AdminImpl();
        this.mu = new UserImpl();
        this.directory = new File(DIR);
        this.fileUsers = new File(DIR + System.getProperty("file.separator") + "fileUsers.dat");
        this.fileOperations = new File(DIR + System.getProperty("file.separator") + "fileOperations.dat");
        this.createFolderAndFiles();
        this.addFileOperations();
        this.addFileUsers();
    }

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
        Map<Integer, Pair<String, Operation>> op;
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

    /**
     * Get controller.
     * 
     * @return the instance of controller
     */
    public static synchronized Controller getController() {
        return SINGLETON;
    }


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


    @Override
    public Set<Object1> getBuyObjects() {
        return this.ma.getBuyObjects();
    }
    @Override
    public Set<Object2> getRentAndStorageObjects() {
        return this.ma.getRentAndStorageObjects();
    }
    @Override
    public Set<Instructor> getInstructors() {
        return this.ma.getInstructors();
    }
    @Override
    public Set<Skipass> getSkipass() {
        return this.ma.getSkipass();
    }
    @Override
    public Set<Season> getSeasons() {
        return this.ma.getSeasons();
    }
    @Override
    public Set<String> getOperationTypes(final Set<Integer> op) {
        return this.ma.getOperationTypes(op);
    }


    @Override
    public Optional<Instructor> getInstructor(final String description) {
        return this.ma.getInstructor(description);
    }
    @Override
    public Optional<Skipass> getSkipass(final String description) {
        return this.ma.getSkipass(description);
    }
    @Override
    public Optional<Season> getSeason(final String detail) {
        return this.ma.getSeason(detail);
    }


    @Override
    public String getBuyPrice(final Object1 obj, final String numObj) {
        if (this.checkObjects(numObj).isPresent()) {
            return this.ma.getBuyPrice(obj, this.checkObjects(numObj).get());
        } else {
            throw new IllegalArgumentException();
        }
    }
    @Override
    public String getRentPrice(final Object2 obj, final String numObj, final String numDays, final Season season) {
        if (this.checkObjects(numObj).isPresent() && this.checkDays(numDays).isPresent()) {
            return this.ma.getRentPrice(obj, this.checkObjects(numObj).get(), this.checkDays(numDays).get(), season);
        } else {
            throw new IllegalArgumentException();
        }
    }
    @Override
    public String getInstructorPrice(final Instructor inst, final String numSkiers, final Season season) {
        if (this.checkStudents(numSkiers).isPresent()) {
            return this.ma.getInstructorPrice(inst, this.checkStudents(numSkiers).get(), season);
        } else {
            throw new IllegalArgumentException();
        }
    }
    @Override
    public String getSkipassPrice(final Skipass skip, final String numObj, final Season season) {
        if (this.checkObjects(numObj).isPresent()) {
            return this.ma.getSkipassPrice(skip, this.checkObjects(numObj).get(), season);
        } else {
            throw new IllegalArgumentException();
        }
    }
    @Override
    public String getStoragePrice(final Object2 obj, final String numObj, final String numDays) {
        if (this.checkObjects(numObj).isPresent() && this.checkDays(numDays).isPresent()) {
            return this.ma.getStoragePrice(obj, this.checkObjects(numObj).get(), this.checkDays(numDays).get());
        } else {
            throw new IllegalArgumentException();
        }
    }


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


    @Override
    public Map<Integer, Pair<String, Pair<String, String>>> getCart() {
        return this.mu.getCartDetails();
    }
    @Override
    public String getCartPrice() {
        return this.mu.getCartTotalPrice();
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
    public void pay(final Pair<String, String> ownerCode, final Pair<String, String> dateCvc) {
        if (this.checkName(ownerCode.getX()).isPresent() && this.checkCardNumber(ownerCode.getY()).isPresent() 
                && this.checkCardDate(dateCvc.getX()).isPresent() && this.checkCardCvc(dateCvc.getY()).isPresent()) {
            this.mu.checkPayment(ownerCode.getY(), dateCvc.getX());
        } else {
            throw new IllegalArgumentException();
        }
    }


    @SuppressWarnings("unchecked")
    private Map<Integer, Pair<String, Operation>>  readOperations() {
        if (this.readFile(this.fileOperations).isPresent()) {
            return (Map<Integer, Pair<String, Operation>>) this.readFile(this.fileOperations).get();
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
    public void registerUser(final Pair<String, String> userPass, final Pair<String, String> nameSur) {
        if (this.checkName(nameSur.getX()).isPresent() && this.checkName(nameSur.getY()).isPresent()
                && this.checkUsers(userPass.getX()).isPresent() && this.checkUsers(userPass.getY()).isPresent()) {
            this.mu.register(userPass, nameSur);
            if (!this.writeFile(this.mu.getUsers(), this.fileUsers).isPresent()) {
                throw new UnsupportedOperationException();
            }
        } else {
            throw new IllegalArgumentException();
        }
    }
    @Override
    public void resetApplication() {
        this.ma.resetOperations();
        if (!this.writeFile(this.ma.getOperations(), this.fileOperations).isPresent()) {
            throw new UnsupportedOperationException();
        }
        //this.mu.resetUsers();
        if (!this.writeFile(this.mu.getUsers(), this.fileUsers).isPresent()) {
            throw new UnsupportedOperationException();
        }
    }


    @Override
    public Set<Integer> getAllOperations() {
        return this.ma.getAllOperations();
    }
    @Override
    public Set<Integer> getUserOperations(final String user) {
        return this.ma.getUserOperations(user);
    }
    @Override
    public Set<Integer> getTypeOperations(final String type) {
        return this.ma.getTypeOperations(type);
    }
    @Override
    public Set<Integer> getUserAndTypeOperations(final String user, final String type) {
        return this.ma.getUserAndTypeOperations(user, type);
    }


    @Override
    public Map<Integer, Pair<String, Operation>> getOperations() {
        return this.ma.getOperations();
    }
    @Override
    public Pair<String, String> getOperationGain(final Integer operation) {
        return this.ma.getOperationGain(operation);
    }
    @Override
    public Pair<String, String> getTotalGain() {
        return this.ma.getTotalGain();
    }

}

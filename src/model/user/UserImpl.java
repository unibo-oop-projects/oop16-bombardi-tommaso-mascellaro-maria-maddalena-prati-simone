package model.user;

import java.text.NumberFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import model.admin.DemoImpl;
import model.admin.Pair;
import model.admin.enums.Instructor;
import model.admin.enums.Object1;
import model.admin.enums.Object2;
import model.admin.enums.Operation;
import model.admin.enums.Season;
import model.admin.enums.Skipass;
import model.user.interfaces.User;
/**
 * 
 */
public class UserImpl extends DemoImpl implements User {

    //CARRELLO
    private final Map<Integer, Pair<Operation, Pair<Double, Double>>> cart = new HashMap<>();
    private final Map<Integer, Pair<Double, Pair<String, String>>> cartDetails = new HashMap<>();
    private int count = 1; 
    //UTENTE
    private final Map<Pair<String, String>, Pair<String, String>> users;
    private Optional<Pair<String, String>> currentUser = Optional.empty();
    //MAGIC NUMBERS AND REPS
    /**
     * months in a year.
     */
    public static final int MONTHS = 12;
    /**
     * String that repeats. 
     */
    public static final String QUANTITY = "Quantita' : ";

    /**
     * initialize users map with demo users.
     */
    public UserImpl() {
        super();
        this.users = super.demoUsers();
    }

    //LOGIN UTENTE
    @Override
    public void register(final Pair<String, String> userPass, final Pair<String, String> nameSurname) {
        for (final Pair<String, String> p : users.keySet()) {
            if (userPass.getX().equals(p.getX())) {
                //USERNAME ALREADY EXIST
                throw new IllegalStateException();
            }
        }
        //CREATE NEW USER
        users.put(userPass, nameSurname);
        this.checkLogin(userPass.getX(), userPass.getY());
    }
    @Override
    public void checkLogin(final String username, final String password) {
        boolean login = false;
        for (final Pair<String, String> p : users.keySet()) {
            if (username.equals(p.getX()) && password.equals(p.getY())) {
                //LOGIN OK
                this.currentUser = Optional.of(new Pair<>(username, password));
                login = true;
            }
        }
        if (!login) {
            throw new UnsupportedOperationException();
        }
    }
    @Override
    public Optional<String> getLoggedUserName() {
        if (this.currentUser.isPresent()) {
            return Optional.of(this.users.get(this.currentUser.get()).getX() + " " + this.users.get(this.currentUser.get()).getY());
        }
        return Optional.empty();
    }
    @Override
    public void logout() {
        this.currentUser = Optional.empty();
    }

    //MEMORIZZAZIONE UTENTI
    @Override
    public void addUsers(final Map<Pair<String, String>, Pair<String, String>> usersMap) {
        for (final Pair<String, String> p : users.keySet()) {
            if (!this.getUsers().containsKey(p)) {
                this.users.put(p, users.get(p));
            }
        }
    }
    @Override
    public Map<Pair<String, String>, Pair<String, String>> getUsers() {
        return users;
    }

    //UTENTE
    @Override
    public Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> checkout(final int savedOps) {
        final Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> completedOps = new HashMap<>();
        for (final int i : this.cart.keySet()) {
            completedOps.put(new Pair<>(i + savedOps, this.currentUser.get().getX()), this.cart.get(i));
        }
        this.currentUser = Optional.empty();
        this.emptyCart();
        return completedOps;
    }

    //CARRELLO
    @Override
    public void buyProduct(final int quantity, final Object1 obj) {
        cart.put(this.count, new Pair<>(Operation.BUY, 
                new Pair<>(obj.getObjectBuyPrice(quantity), obj.getObjectBuyPrice(1))));
        cartDetails.put(this.count, new Pair<>(obj.getObjectBuyPrice(quantity), 
                new Pair<>("Acquisto " + obj.getObjectDescription(), QUANTITY + quantity)));
        this.count++;
    }
    @Override
    public void rentProduct(final int quantity, final Object2 obj, final int duration, final Season season) {
        cart.put(this.count, new Pair<>(Operation.RENT, 
                new Pair<>(obj.getObjectRentPrice(quantity, duration, season), obj.getObjectRentPrice(quantity, 1, season))));
        cartDetails.put(this.count, new Pair<>(obj.getObjectRentPrice(quantity, duration, season), 
                new Pair<>("Noleggio " + obj.getObjectDescription(), QUANTITY + quantity + "  //  Numero Giorni : " + duration)));
        this.count++;
    }
    @Override
    public void depositProduct(final int numObj, final int duration, final Object2 obj) {
        cart.put(this.count, new Pair<>(Operation.STORAGE, 
                new Pair<>(obj.getObjectStoragePrice(numObj, duration), (double) duration)));
        cartDetails.put(this.count, new Pair<>(obj.getObjectStoragePrice(numObj, duration), 
                new Pair<>("Deposito " + obj.getObjectDescription(), QUANTITY + numObj + "  //  Numero Giorni : " + duration)));
        this.count++;
    }
    @Override
    public void bookLesson(final int numStudents, final Season season, final Instructor instructor) {
        cart.put(this.count, new Pair<>(Operation.INSTRUCTOR, 
                new Pair<>(instructor.getInstructorPrice(numStudents, season), instructor.getDuration())));
        cartDetails.put(this.count, new Pair<>(instructor.getInstructorPrice(numStudents, season), 
                new Pair<>("Lezione con " + instructor.getInstructorDescription(), "Numero studenti : " + numStudents)));
        this.count++;
    }
    @Override
    public void buySkiPass(final int quantity, final Skipass skipass, final Season season) {
        cart.put(this.count, new Pair<>(Operation.SKIPASS, 
                new Pair<>(skipass.getSkipassPrice(quantity, season), skipass.getDuration())));
        cartDetails.put(this.count, new Pair<>(skipass.getSkipassPrice(quantity, season), 
                new Pair<>("Acquisto Skipass per " + skipass.getSkipassDescription(), QUANTITY + quantity)));
        this.count++;
    }
    @Override
    public void removeFromCart(final int index) {
        if (index <= cart.size()) {
            for (int i = index; i < cart.keySet().size(); i++) {
                cart.replace(i, cart.get(i), cart.get(i + 1));
                cartDetails.replace(i, cartDetails.get(i), cartDetails.get(i + 1));
            }
            cart.remove(cart.keySet().size());
            cartDetails.remove(cartDetails.keySet().size());
            this.count--;
        } else {
            throw new IllegalArgumentException();
        }
    }
    @Override
    public Map<Integer, Pair<String, Pair<String, String>>> getCartDetails() {
        final Map<Integer, Pair<String, Pair<String, String>>> cd = new HashMap<>();
        for (final int i : this.cartDetails.keySet()) {
            cd.put(i, new Pair<>(this.round(this.cartDetails.get(i).getX()), this.cartDetails.get(i).getY()));
        }
        return cd;
    }
    @Override
    public void emptyCart() {
        this.count = 1;
        this.cart.clear();
        this.cartDetails.clear();
    }
    @Override
    public String getCartTotalPrice() {
        double totalPrice = 0;
        for (final int i : this.cartDetails.keySet()) {
            totalPrice = totalPrice + this.cartDetails.get(i).getX();
        }
        return this.round(totalPrice);
    }

    //PAGAMENTO
    @Override
    public void checkPayment(final String code, final String date)  {
        if (!this.checkDate(date) || !this.checkCardCode(code)) {
            throw new IllegalArgumentException();
        }
    }
    //CHECK PER IL PAGAMENTO
    private boolean checkCardCode(final String code) {
        if (!code.isEmpty() && code.length() == 16) {
            try {
                Long.parseLong(code);
            } catch (NumberFormatException e) { 
                return false;
            }
            return true;
        }
        return false;
    }
    private boolean checkDate(final String date) {
        final String expireMonth = date.substring(0, 2);
        final String expireYear = date.substring(3, 7);
        int month = 0;
        int year = 0;
        final Calendar today = Calendar.getInstance();

        if (date.substring(2, 3).equals("/")) {
            try {
                month = Integer.parseInt(expireMonth);
                year = Integer.parseInt(expireYear);
            } catch (NumberFormatException e) { 
                return false;
            }
            if ((month <= MONTHS) && (month > 0)) {
                if (year > today.get(Calendar.YEAR)) {
                    return true;
                } else if (year == today.get(Calendar.YEAR) && month >= today.get(Calendar.MONTH)) {
                    return true;
                }
            }
        }
        return false;
    }

    //ARROTONDAMENTO PREZZI
    private String round(final double num) {
        final NumberFormat numForm = NumberFormat.getInstance();
        numForm.setMaximumFractionDigits(2);
        numForm.setMinimumFractionDigits(2);
        return numForm.format(num);
    }
}
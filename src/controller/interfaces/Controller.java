package controller.interfaces;

import java.util.Map;
import java.util.Optional;
import java.util.Set;

import model.admin.Pair;
import model.admin.enums.Instructor;
import model.admin.enums.Object1;
import model.admin.enums.Object2;
import model.admin.enums.Operation;
import model.admin.enums.Season;
import model.admin.enums.Skipass;

public interface Controller {

    //AUTENTICAZIONE UTENTI E PROPRIETARI
    void loginAdmin(String username, String password) throws IllegalArgumentException;
    void logoutAdmin();
    Optional<String> getCurrentAdmin();
    void loginUser(String username, String password) throws IllegalArgumentException;
    void logoutUser();
    Optional<String> getCurrentUser();

    //VISUALIZZAZIONE ARTICOLI DISPONIBILI
    Set<Object1> getBuyObjects();
    Set<Object2> getRentAndStorageObjects();
    Set<Instructor> getInstructors();
    Set<Skipass> getSkipass();
    Set<Season> getSeasons();
    Set<Operation> getOperationTypes();
    Instructor getInstructor(String description);
    Skipass getSkipass(String description);
    Season getSeason(String detail);
    Operation getOperationType(String description);

    //CALCOLO PREZZO OPERAZIONE
    String getBuyPrice(Object1 obj, String numObj) throws IllegalArgumentException;
    String getRentPrice(Object2 obj, String numObj, String numDays, Season season) throws IllegalArgumentException;
    String getInstructorPrice(Instructor inst, String numSkiers, Season season) throws IllegalArgumentException;
    String getSkipassPrice(Skipass skip, String numObj, Season season) throws IllegalArgumentException;
    String getStoragePrice(Object2 obj, String numObj, String numDays) throws IllegalArgumentException;

    //AGGIUNTA ARTICOLI E SERVIZI AL CARRELLO
    void addBuyObject(Object1 obj, String numObj) throws IllegalArgumentException;
    void addRentObject(Object2 obj, String numObj, String numDays, Season season) throws IllegalArgumentException;
    void addInstructor(Instructor type, String numStudents, Season season) throws IllegalArgumentException;
    void addSkipass(Skipass type, String numObj, Season season) throws IllegalArgumentException;
    void addStorage(Object2 obj, String numObj, String numDays) throws IllegalArgumentException;

    //GESTIONE E VISUALIZZAZIONE DEL CARRELLO
    Map<Integer, Pair<String, Pair<String, String>>> getCart();
    String getCartPrice();
    void removeOperation(String index) throws IllegalArgumentException;
    void removeAllOperations();
    void pay(String owner, String code, String date, String cvc) throws IllegalArgumentException;

    //MEMORIZZAZIONE OPERAZIONI E UTENTI
    void completeOperations() throws UnsupportedOperationException;
    void registerUser(String username, String password, String name, String surname) throws IllegalArgumentException, UnsupportedOperationException;

    //GESTIONE OPERAZIONI E SALDO NEGOZIO
    Set<Pair<Integer, String>> getAllOperations();
    Set<Pair<Integer, String>> getUserOperations(String user);
    Set<Pair<Integer, String>> getTypeOperations(Operation type);
    Set<Pair<Integer, String>> getUserAndTypeOperations(String user, Operation type);
    String getOperationDescription(Pair<Integer, String> operation);
    String getOperationDetail(Pair<Integer, String> operation);
    Pair<String, String> getOperationGain(Pair<Integer, String> operation);
    Pair<String, String> getTotalGain();

}

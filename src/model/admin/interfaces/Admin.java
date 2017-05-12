package model.admin.interfaces;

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

public interface Admin {

    //AUTENTICAZIONE PROPRIETARI
    void loginAdmin(String username, String password) throws UnsupportedOperationException;
    void logoutAdmin();
    Optional<String> getCurrentAdmin();

    //VISUALIZZAZIONE ARTICOLI DISPONIBILI
    Set<Object1> getBuyObjects();
    Set<Object2> getRentAndStorageObjects();
    Set<Instructor> getInstructors();
    Set<Skipass> getSkipass();
    Set<Season> getSeasons();
    Set<Operation> getOperationTypes();
    Instructor getInstructor(String description);
    Skipass getSkipass(String description);
    Season getSeason(String description);
    Operation getOperationType(String description);

    //CALCOLO PREZZO
    double getBuyPrice(Object1 obj, int numObj);
    double getRentPrice(Object2 obj, int numObj, int numDays, Season season);
    double getInstructorPrice(Instructor inst, int numSkiers, Season season);
    double getSkipassPrice(Skipass skip, int numObj, Season season);
    double getStoragePrice(Object2 obj, int numObj, int numDays);

    //MEMORIZZAZIONE OPERAZIONI
    void addOperations(Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> operations);
    Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> getOperations();

    //GESTIONE OPERAZIONI
    Set<Pair<Integer, String>> getAllOperations();
    Set<Pair<Integer, String>> getUserOperations(String user);
    Set<Pair<Integer, String>> getTypeOperations(Operation type);
    Set<Pair<Integer, String>> getUserAndTypeOperations(String user, Operation type);
    String getOperationDescription(Pair<Integer, String> operation);
    String getOperationDetail(Pair<Integer, String> operation);

    //CALCOLO INCASSI E GUADAGNI
    String round(double num);
    Pair<String, String> getTotalRoundedGain();
    Pair<String, String> getOperationRoundedGain(Pair<Integer, String> operation);

}

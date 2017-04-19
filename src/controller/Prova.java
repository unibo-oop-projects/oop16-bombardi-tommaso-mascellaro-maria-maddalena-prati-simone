package controller;

import model.admin.Instructor;
import model.admin.Object1;
import model.admin.Object2;
import model.admin.Operation;
import model.admin.Pair;
import model.admin.Season;
import model.admin.Skipass;

public class Prova {
	
    private void stampa(ControllerImpl ci, Pair<Integer, String> oper) {
    	System.out.print(oper.getX()+" // ");
    	System.out.print(oper.getY()+" // ");
    	System.out.print(ci.getOperationDescription(oper)+" // ");
    	System.out.print(ci.getOperationDetails(oper)+" // ");
    	System.out.print(ci.getOperationGain(oper).getX()+" // ");
    	System.out.print(ci.getOperationGain(oper).getY());       	
    	System.out.println();
    }
	
    public static void main(final String[] args) {
    	
    	ControllerImpl ci = new ControllerImpl();
    	Prova pr = new Prova();
        
    	ci.loginAdmin("tommi96", "96tommi");
        
        System.out.println("ACQUISTO");
        for(Object1 obj : ci.getBuyObjects()) {
        	System.out.println(obj.getObjectDescription()+" --->> "+obj.getObjectBuyPrice(1));
        	System.out.println(ci.getBuyPrice(obj, ""+3));
        }
        System.out.println("NOLEGGIO E DEPOSITO");
        for(Object2 obj : ci.getRentAndStorageObjects()) {
        	System.out.println(obj.getObjectDescription()+" --->> "+obj.getObjectRentPrice(1, 1, Season.MID_SEASON)+" --->> "+obj.getObjectStoragePrice(1, 1));
        }
        System.out.println("MAESTRO");
        for(Instructor inst : ci.getInstructors()) {
        	System.out.println(inst.getInstructorDescription()+" --->> "+inst.getInstructorPrice(1, Season.MID_SEASON)+" --->> "+inst.getDuration());
        }
        System.out.println("SKIPASS");
        for(Skipass skip : ci.getSkipass()) {
        	System.out.println(skip.getSkipassDescription()+" --->> "+skip.getSkipassPrice(1, Season.MID_SEASON)+" ---> "+skip.getDuration());
        }
        
        System.out.println("TUTTE LE OPERAZIONI");
        for(Pair<Integer, String> oper : ci.getAllOperations()) {
        	pr.stampa(ci, oper);
        }
        System.out.println("OPERAZIONI DELLO USER CICCIO");
        for(Pair<Integer, String> oper : ci.getUserOperations("ciccio")) {
        	pr.stampa(ci, oper);
        }
        System.out.println("OPERAZIONI DI TIPO ACQUISTO");
        for(Pair<Integer, String> oper : ci.getTypeOperations(Operation.BUY)) {
        	pr.stampa(ci, oper);
        }
        System.out.println("OPERAZIONI DELLO USER CICCIO DI TIPO SKIPASS");
        for(Pair<Integer, String> oper : ci.getUserAndTypeOperations("ciccio", Operation.SKIPASS)) {
        	pr.stampa(ci, oper);
        }
        
        System.out.println("INCASSO TOTALE= "+ci.getTotalGain().getX());
        System.out.println("GUADAGNO TOTALE= "+ci.getTotalGain().getY());
       
    }

}

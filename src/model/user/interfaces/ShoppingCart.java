package model.user.interfaces;

import model.admin.enums.Instructor;
import model.admin.enums.Object1;
import model.admin.enums.Object2;
import model.admin.enums.Season;
import model.admin.enums.Skipass;

public interface ShoppingCart {
	
	public void buyProduct(int quantity, Object1 obj);
    
    public void rentProduct(int quantity, Object2 obj, int duration, Season season);
    
    public void depositProduct(int numObj, int duration, Object2 obj);
    
    public void bookLesson(int numStudents, Season season, Instructor instructor);
    
    public void buySkiPass(int quantity, Skipass skipass, Season season);
	
	public void removeFromCart(int index) throws IllegalArgumentException;
	
	public void printCartDetails();
	
	public void emptyCart();
	
}

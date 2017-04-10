package model.user.interfaces;

public interface User {
	
	public void buyProduct(int quantity, Object1 obj);
    
    public void noloProduct(int quantity, Object2 obj, int duration, Season season);
    
    public void depositProduct(int duration, Object2 obj, Season season);
    
    public void bookLesson(int numPeople, int duration, Season season, boolean instructorType);
    
    public void buySkiPass(int quantity, int duration, Season season);
}

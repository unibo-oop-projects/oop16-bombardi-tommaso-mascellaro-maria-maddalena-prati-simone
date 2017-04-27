package model.user.interfaces;

public interface UserLogin {
	
	public void register(String username, String password, String name, String surname) throws IllegalStateException;
    
    public boolean checkLogin(String username, String password);
}

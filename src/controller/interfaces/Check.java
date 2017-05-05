package controller.interfaces;

import java.util.Optional;

public interface Check {
	
	public Optional<Integer> checkObjects (String num);
	public Optional<Integer> checkDays (String num);
	public Optional<Integer> checkStudents (String num);
	public Optional<Integer> checkIndex (String num);
    public Optional<String> checkName(String str);
	public Optional<String> checkUsers (String str);
    public Optional<String> checkCardOwner(String str);
    public Optional<String> checkCardNumber(String str);
	public Optional<Integer> checkCardCvc (String num);
	public Optional<String> checkCardDate (String num);
	
}

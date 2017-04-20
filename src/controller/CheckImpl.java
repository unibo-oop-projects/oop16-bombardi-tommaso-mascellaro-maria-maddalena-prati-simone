package controller;

import java.util.Optional;

import controller.interfaces.Check;

public class CheckImpl implements Check {
	
	public Optional<Integer> checkObjects (String num) {
		Optional<Integer> op = Optional.empty();
		if(this.checkInteger(num)) {
			Integer val = new Integer(num);
			if(val>=1&&val<=10) op = Optional.of(val);	
		}
		return op;
	}
	public Optional<Integer> checkDays (String num) {
		Optional<Integer> op = Optional.empty();
		if(this.checkInteger(num)) {
			Integer val = new Integer(num);
			if(val>=1&&val<=20) op = Optional.of(val);	
		}
		return op;
	}
	public Optional<Integer> checkStudents (String num) {
		Optional<Integer> op = Optional.empty();
		if(this.checkInteger(num)) {
			Integer val = new Integer(num);
			if(val>=1&&val<=4) op = Optional.of(val);	
		}
		return op;
	}
	public Optional<String> checkUsers (String info) {
		Optional<String> op = Optional.empty();
		if(this.checkString(info)) {
			if(info.length()>=5&&info.length()<=8) op = Optional.of(info);
		}
		return op;
	}	
    private boolean checkInteger(String num) {
        int verifica=0;
        try {
            verifica=Integer.parseInt(num);
            if (verifica>0) return true;
            else return false;
        } catch (NumberFormatException n) {
            return false;
        }
    }
    private boolean checkString(String str) {
        if (!str.isEmpty()&&!this.checkInteger(str)) return true;
        else return false;
    }

}

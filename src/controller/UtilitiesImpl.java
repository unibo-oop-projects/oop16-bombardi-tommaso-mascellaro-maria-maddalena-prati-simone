package controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Optional;

import controller.interfaces.Check;
import controller.interfaces.Save;

public class UtilitiesImpl implements Check, Save {

	//CHECK FUNCTIONS	
	public Optional<Integer> checkObjects (String num) {
		return this.checkNumber(num, 1, 10);
	}
	public Optional<Integer> checkDays (String num) {
		return this.checkNumber(num, 1, 20);
	}
	public Optional<Integer> checkStudents (String num) {
		return this.checkNumber(num, 1, 4);
	}
	public Optional<Integer> checkIndex (String num) {
		return this.checkNumber(num, 1);
	}
    public Optional<String> checkName(String str) {
     	boolean check=true;
    	for(int i=0;i<str.length();i++) {
    		char c=str.charAt(i);
    		if(!Character.isLetter(c)) check=false;
    	}
    	if(str.isEmpty()||!check) return Optional.empty();
    	else return Optional.of(str);
    }
	public Optional<String> checkUsers (String str) {
		return this.checkString(str, 5, 8);
	}
    public Optional<String> checkCardOwner(String str) {
     	boolean check=true;
    	for(int i=0;i<str.length();i++) {
    		char c=str.charAt(i);
    		if(!Character.isLetter(c)&&!Character.isWhitespace(c)) check=false;
    	}
    	if(str.isEmpty()||!check) return Optional.empty();
    	else return Optional.of(str);
    }
    public Optional<String> checkCardNumber(String str) {
     	return this.checkString(str, 16, 16);
    }
	public Optional<Integer> checkCardCvc (String num) {
		return this.checkNumber(num, 1, 999);
	}
	public Optional<String> checkCardDate (String str) {
		return this.checkString(str, 7, 7);
	}
 	private Optional<Integer> checkNumber (String num, int min, int max) {
		Optional<Integer> op = Optional.empty();
		if(this.checkInteger(num)) {
			Integer val = new Integer(num);
			if(val>=min&&val<=max) op = Optional.of(val);	
		}
		return op;
	}
 	private Optional<Integer> checkNumber (String num, int min) {
		Optional<Integer> op = Optional.empty();
		if(this.checkInteger(num)) {
			Integer val = new Integer(num);
			if(val>=min) op = Optional.of(val);	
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
	private Optional<String> checkString (String str, int min, int max) {
		Optional<String> op = Optional.empty();
		if(this.checkString(str)) {
			if(str.length()>=min&&str.length()<=max) op = Optional.of(str);
		}
		return op;
	}
    private boolean checkString(String str) {
        if (!str.isEmpty()&&!this.checkInteger(str)) return true;
        else return false;
    }
    
    //SAVE FUNCTIONS
    public File createFile(File f) {
        if (!f.exists()) {
            try {
                f.createNewFile();
            } catch (IOException e) {
                throw new IllegalStateException();
            }
        }
        else {
        	if(!f.isFile()) {
            	try {
            		f.delete();
                    f.createNewFile();
            	} catch (SecurityException se) {
            		throw new IllegalStateException();
	        	} catch (IOException e) {
	        		throw new IllegalStateException();
	            }
        	}
        }
        return f;
    }
    public File createDir(File d) {
        if (!d.exists()) {
        	try {
        		d.mkdir();
        	} catch (SecurityException se) {
        		throw new IllegalStateException();
            }   
        }
        else {
        	if(!d.isDirectory()) {
            	try {
            		d.delete();
            		d.mkdir();
            	} catch (SecurityException se) {
            		throw new IllegalStateException();
                }
        	}
        }
        return d;
    }
    public Optional<File> writeFile(Object obj, File f) {
    	Optional<File> file;
        if (!f.exists()) {
            f=this.createFile(f);
        }
        try {
            ObjectOutputStream fileWriter=new ObjectOutputStream(new FileOutputStream(f));
            fileWriter.writeObject(obj);
            file=Optional.of(f);
            fileWriter.close();
        } catch (IOException e) {
            file=Optional.empty();
        }
        return file;
    }
    public Optional<Object> readFile(File f) {
        Optional<Object> obj;
        try {
            ObjectInputStream fileReader=new ObjectInputStream(new FileInputStream(f));
            obj=Optional.of(fileReader.readObject());
            fileReader.close();
        } catch (IOException e1) {
            obj=Optional.empty();
        } catch (ClassNotFoundException e) {
            obj=Optional.empty();
        }
        return obj;
    }
	
	
}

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
	public Optional<String> checkUsers (String info) {
		Optional<String> op = Optional.empty();
		if(this.checkString(info)) {
			if(info.length()>=5&&info.length()<=8) op = Optional.of(info);
		}
		return op;
	}
	public Optional<Integer> checkObjects (String num) {
		return this.checkNumber(num, 10);
	}
	public Optional<Integer> checkDays (String num) {
		return this.checkNumber(num, 20);
	}
	public Optional<Integer> checkStudents (String num) {
		return this.checkNumber(num, 4);
	}
	private Optional<Integer> checkNumber (String num, int max) {
		Optional<Integer> op = Optional.empty();
		if(this.checkInteger(num)) {
			Integer val = new Integer(num);
			if(val>=1&&val<=max) op = Optional.of(val);	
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

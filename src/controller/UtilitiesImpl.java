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
		return this.checkNumber(num, 10);
	}
	public Optional<Integer> checkDays (String num) {
		return this.checkNumber(num, 20);
	}
	public Optional<Integer> checkStudents (String num) {
		return this.checkNumber(num, 4);
	}
	public Optional<Integer> checkIndex (String num) {
		return this.checkNumber(num);
	}
    public Optional<String> checkName(String str) {
     	int charCount=0;
     	boolean check=true;
    	for(int i=0;i<str.length();i++) {
    		char c=str.charAt(i);
    		if(Character.isLetter(c)) charCount++;
    		else {
    			if(!Character.isSpaceChar(c)) check=false;
    		}
    	}
    	if(charCount<3||!check) return Optional.empty();
    	else return Optional.of(str);
    }
	public Optional<String> checkUsers (String str) {
		return this.checkString(str, 5, 8);
	}
    public Optional<String> checkCardNumber(String str) {
     	return this.checkLength(str, 16, 16);
    }
	public Optional<String> checkCardDate (String str) {
		return this.checkLength(str, 7, 7);
	}
	public Optional<Integer> checkCardCvc (String num) {
		if(this.checkLength(num, 3, 3).isPresent()) {
			return this.checkNumber(num, 999);
		}
		else return Optional.empty();		
	}
 	private Optional<Integer> checkNumber (String num, int max) {
 		if(this.checkNumber(num).isPresent()){
 			if(this.checkNumber(num).get()>max) return Optional.empty();
 		}
 		return this.checkNumber(num);
	}
 	private Optional<Integer> checkNumber (String num) {
		Optional<Integer> op = Optional.empty();
		if(this.checkInteger(num)) {
			Integer val = new Integer(num);
			if(val>=1) op = Optional.of(val);	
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
		if(!str.isEmpty()&&!this.checkInteger(str)) return this.checkLength(str, min, max);
		else return Optional.empty();
	}
	private Optional<String> checkLength (String str, int min, int max) {
		if(str.length()>=min&&str.length()<=max) return Optional.of(str);
		else return Optional.empty();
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
            		if(!f.delete()) throw new IllegalStateException();
                    if(!f.createNewFile()) throw new IllegalStateException();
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
            		if(!d.delete()) throw new IllegalStateException();
            		if(!d.mkdir()) throw new IllegalStateException();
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

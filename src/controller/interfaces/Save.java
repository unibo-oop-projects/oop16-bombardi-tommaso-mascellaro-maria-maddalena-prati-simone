package controller.interfaces;

import java.io.File;
import java.util.Optional;

public interface Save {
	
    public File createFile(File f) throws IllegalArgumentException;

    public File createDir(File d) throws IllegalArgumentException;
   
    public Optional<File> writeFile(Object obj, File f) throws IllegalArgumentException;

    public Optional<Object> readFile(File f) throws IllegalArgumentException;

}

package controller.interfaces;

import java.io.File;
import java.util.Optional;

public interface Save {
	
    public File createFile(File f) throws IllegalStateException;
    public File createDir(File d) throws IllegalStateException;
    public Optional<File> writeFile(Object obj, File f);
    public Optional<Object> readFile(File f);

}

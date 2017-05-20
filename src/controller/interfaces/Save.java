package controller.interfaces;

import java.io.File;
import java.util.Optional;

public interface Save {

    File createFile(File f) throws IllegalStateException;
    File createDir(File d) throws IllegalStateException;
    void deleteFile(File f) throws IllegalStateException;
    Optional<File> writeFile(Object obj, File f);
    Optional<Object> readFile(File f);

}

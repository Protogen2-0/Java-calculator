package fileSystem.history;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

import static externalMethods.Print.print;
import static fileSystem.history.MakeSureThisFileExists.makeSureThisFileExists;

public class ImportHistoryFromFile {
    public static ArrayList<String> importHistoryFromFile(Path path){
        makeSureThisFileExists(path);
        ArrayList<String> listOfStrings = new ArrayList<>();
        try{
            listOfStrings = new ArrayList<>(Files.readAllLines(path));
        } catch (IOException e){
            print("""
                    can't import history
                    at path: %s
                    error: %s
                    """.formatted(path.toAbsolutePath(), e));
        }
        return listOfStrings;
    }
}

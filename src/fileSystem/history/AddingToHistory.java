package fileSystem.history;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

import static externalMethods.Print.print;
import static fileSystem.history.ImportHistoryFromFile.importHistoryFromFile;
import static fileSystem.history.MakeSureThisFileExists.makeSureThisFileExists;
import static fileSystem.history.SaveDeletingHistory.saveDeletingHistory;

public class AddingToHistory {
    public static void addingToHistory(Path path, ArrayList<String> initialArray){
        makeSureThisFileExists(path);
        ArrayList<String> importedArray = importHistoryFromFile(path);
        ArrayList<String> combined = initialArray;
        combined.addAll(importedArray);
        saveDeletingHistory(path);
        try{
            Files.write(path, combined);
        } catch (IOException e) {
            print("""
                    can't add to history
                    at path: %s
                    init arr: %s
                    imported arr: %s
                    error: %s
                    """.formatted(path.toAbsolutePath(), initialArray, importedArray, e));
        }
    }
}

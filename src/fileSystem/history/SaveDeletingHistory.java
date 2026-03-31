package fileSystem.history;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static externalMethods.Print.*;
import static fileSystem.history.MakeSureThisFileExists.*;

public class SaveDeletingHistory {
    public static void saveDeletingHistory(Path path){
        makeSureThisFileExists(path);
        try{
            Files.write(path, new byte[]{});
        } catch (IOException e) {
            print("""
                    can't save-delete history
                    at path: %s
                    error : %s
                    """.formatted(path.toAbsolutePath(), e));
        }
        makeSureThisFileExists(path);
    }
}

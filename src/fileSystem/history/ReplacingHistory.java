package fileSystem.history;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

import static externalMethods.Print.print;
import static fileSystem.history.MakeSureThisFileExists.*;

public class ReplacingHistory {
    public static void replacingHistory(Path path, ArrayList<String> initialArray) {
        makeSureThisFileExists(path);
        try {
            Files.write(path, initialArray);
        } catch (IOException e) {
            print("""
                    can't rewrite file
                    at path : %s
                    init arr: %s
                    error: %s
                    """.formatted(path.toAbsolutePath(), initialArray, e));
        }
    }
}

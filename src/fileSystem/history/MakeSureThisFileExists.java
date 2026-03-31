package fileSystem.history;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static externalMethods.Print.print;

public class MakeSureThisFileExists {
    public static void makeSureThisFileExists(Path path){
        if(!Files.exists(path)){
            print("no file found, creating new file...");
            try{
                Files.createFile(path);
                print("new file created");
            }
            catch (IOException e) {
                print("""
                        can't create new file
                        at path: %s
                        error: %s
                        """.formatted(path.toAbsolutePath(), e));
            }
        }
        print("file already exists...");
    }
}

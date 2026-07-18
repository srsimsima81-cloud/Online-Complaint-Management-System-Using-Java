package src.utility;

import java.io.File;

public class FileManager {

    public static void createDataFolder() {

        File folder = new File("data");

        if (!folder.exists()) {

            folder.mkdir();

        }

    }

    public static boolean fileExists(String path) {

        File file = new File(path);

        return file.exists();

    }

}
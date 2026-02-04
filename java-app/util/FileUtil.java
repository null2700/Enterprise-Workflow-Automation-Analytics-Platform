package util;

import java.io.*;
import java.util.*;

public class FileUtil {
    public static void append(String file, String data) {
        try {
            FileWriter fw = new FileWriter(file, true);
            fw.write(data + "\n");
            fw.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static List<String> read(String file) {
        try {
            return new BufferedReader(new FileReader(file)).lines().toList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void overwrite(String file, List<String> data) {
        try {
            FileWriter fw = new FileWriter(file);
            for (String s : data) fw.write(s + "\n");
            fw.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

package MenampilkanNamaFile;

import java.io.File;

public class ListFile {
    public static void main(String[] args) {
        var directory = new File("C:/Users");

        if (directory.exists() && directory.isDirectory()) {
            File[] files = directory.listFiles();
            for(File file : files) {
                System.out.println(file.getName());
            }
        } else {
            System.out.println("Direktori tidak ditemukan");
        }
    }
}

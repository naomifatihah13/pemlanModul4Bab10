package UkuranFile;

import java.io.File;

public class UkuranFile {
    public static void main(String[] args) {
        var file = new File("test.txt");

        if (file.exists()) {
            double sizeBytes = file.length();
            if (sizeBytes < 1024 * 1024) {
                double kb = sizeBytes / 1024;
                System.out.println("Ukuran file: " + kb + " KB");
            } else {
                double mb = sizeBytes / (1024 * 1024);
                System.out.println("Ukuran file: " + mb + " MB");
            }
        } else {
            System.out.println("File tidak ditemukan");
        }
    }
}
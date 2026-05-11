package MenghapusDirektori;

import java.io.File;

public class HapusDirektori {
    public static void main(String[] args) {
        var folder = new File("C:/Data");

        if (folder.exists() && folder.isDirectory()) {
            File[] files = folder.listFiles();
            for (File file : files) {
               file.delete();
            }
            folder.delete();
            System.out.println("Direktori dan isinya berhasil dihapus");
        } else {
            System.out.println("Direktori tidak ditemukan");
        }
    }
}

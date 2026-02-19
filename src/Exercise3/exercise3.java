package Exercise3;

import java.io.File;

public class exercise3 {
    public static void main(String[] args) {
        String path = ("C:\\Users\\super\\Documents");
        String filename = ("test.txt");

        find(path, filename);
    }

    public static void find(String path, String filename) {
            File file = new File(path);

            if (!file.exists()) {
                return;
            }

            if (file.isDirectory()) {
                File[] files = file.listFiles();

                if (files != null) {
                    for (File f : files) {
                        find(f.getAbsolutePath(), filename);
                    }
                }
            }

            if (file.isFile() && file.getName().equals(filename)) {
                System.out.println("File Found: " + file.getAbsolutePath());
            }
        }

}

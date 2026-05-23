package FileIO;

import java.io.*;

public class FileHelper {
    private static final String BALANCE_FILE = "FileIO/balance.txt";

    // Initialize balance file if not exist
    public static void initialize() {
        File file = new File(BALANCE_FILE);
        if (!file.exists()) {
            try (FileWriter fw = new FileWriter(file)) {
                fw.write("0"); // Initial balance
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    // Read current balance
    public static int readBalance() {
        try (BufferedReader br = new BufferedReader(new FileReader(BALANCE_FILE))) {
            String line = br.readLine();
            return Integer.parseInt(line.trim());
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
            return 0; 
        }
    }

    // Write updated balance
    public static void writeBalance(int newBalance) {
        try (FileWriter fw = new FileWriter(BALANCE_FILE)) {
            fw.write(String.valueOf(newBalance));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
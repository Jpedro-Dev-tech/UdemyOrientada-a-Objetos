import java.io.*;

public class Main {
    public static void main(String[] args) {
        String[] lines = new String[] {"Boa noite", "Boa tarde", "Bom dia"};

        String path = "c:\\temporaria\\out.txt";

        try(BufferedWriter br = new BufferedWriter(new FileWriter(path, true))) {
            for (String line : lines) {
                br.write(line);
                br.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
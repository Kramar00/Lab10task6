import java.io.*;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first three digits of the bank number: ");
        String digits = sc.nextLine().trim();

        URL url = new URL("https://ewib.nbp.pl/plewibnra?dokNazwa=plewibnra.txt");
        boolean found = false;

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(url.openStream(), Charset.forName("IBM852")))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\t");

                if (parts[0].trim().equals(digits)) {
                    System.out.println("Bank number: " + digits);
                    System.out.println("Your account is in: " + parts[1].trim());
                    found = true;
                    break;
                }
            }
        }

        if (!found) {
            System.out.println("Bank not found");
        }
    }
}

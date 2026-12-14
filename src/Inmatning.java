import java.util.Scanner;

public class Inmatning {

    private final Scanner scanner;

    public Inmatning(Scanner scanner) {
        this.scanner = scanner;
    }

    public int lasHeltal(String fraga) {
        while (true) {
            System.out.print(fraga);
            String rad = scanner.nextLine().trim();
            try {
                return Integer.parseInt(rad);
            } catch (NumberFormatException e) {
                System.out.println("Ange ett heltal, till exempel 3.");
            }
        }
    }

    public int lasHeltal(String fraga, int min, int max) {
        while (true) {
            int tal = lasHeltal(fraga);
            if (tal >= min && tal <= max) {
                return tal;
            }
            System.out.println("Talet måste vara mellan " + min + " och " + max + ".");
        }
    }

    public double lasDecimaltal(String fraga) {
        while (true) {
            System.out.print(fraga);
            String rad = scanner.nextLine().trim().replace(',', '.');
            try {
                double tal = Double.parseDouble(rad);
                if (tal > 0) {
                    return tal;
                }
                System.out.println("Talet måste vara större än 0.");
            } catch (NumberFormatException e) {
                System.out.println("Ange ett tal, till exempel 2.5 eller 2,5.");
            }
        }
    }

    public String lasText(String fraga) {
        while (true) {
            System.out.print(fraga);
            String rad = scanner.nextLine().trim();
            if (!rad.isEmpty()) {
                return rad;
            }
            System.out.println("Fältet får inte vara tomt.");
        }
    }
}
import java.util.Scanner;

public class Inmatning {
    private final Scanner scanner;

    public Inmatning(Scanner scanner){
        if(scanner == null){
            throw new IllegalArgumentException("Scanner får inte vara null.");
        }
        this.scanner = scanner;
    }

    public String lasText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = scanner.nextLine().strip();
            if (!text.isEmpty()) {
                return text;
            }
            System.out.println("Värdet får inte vara tomt.");
        }
    }

    public int lasHeltal(String prompt) {
        while (true) {
            System.out.print(prompt);
            String rad = scanner.nextLine().strip();
            try {
                return Integer.parseInt(rad);
            } catch (NumberFormatException e) {
                System.out.println("Ange ett giltigt heltal.");
            }
        }
    }

    public int lasPositivtHeltal(String prompt) {
        while (true) {
            int tal = lasHeltal(prompt);
            if (tal > 0) {
                return tal;
            }
            System.out.println("Ange ett heltal större än 0.");
        }
    }

    public int lasVal(String prompt, int min, int max){
        if(min > max){
            throw new IllegalArgumentException("Minsta tillåtna värdet kan inte vara större än det högsta");
        }

        while (true) {
            int val = lasHeltal(prompt);
            if(val >= min && val <= max){
                return val;
            }
            System.out.println("Välj ett tal mellan " + min + " och " + max + ".");
        }
    }

    public double lasPositivtDecimaltal(String prompt){
        while (true) {
            System.out.print(prompt);
            String rad = scanner.nextLine().strip().replace(",", ".");
            try {
                double tal = Double.parseDouble(rad);
                if(Double.isFinite(tal) && tal > 0){
                    return tal;
                }
            } catch (NumberFormatException e) {
                System.out.println("Ange ett giltigt tal större än 0.");
                continue;
            }
             System.out.println("Ange ett giltigt tal större än 0.");
        }
    }

}

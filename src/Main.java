import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Verktygsregister register = new Verktygsregister();

        System.out.println("--- Alla verktyg ---");
        for (Verktyg v : register.getAlla()){
            System.out.println(v.beskriv());
        }

        Scanner scanner = new Scanner(System.in);
        System.out.print("Sök efter namn eller märke: ");
        String sokord = scanner.nextLine().strip();
        int antalSokResultat = 0;
        if (sokord.isEmpty()) {
            System.out.println("Skriv ett sökord.");
        } else {
            List<Verktyg> resultat = register.sokEfterText(sokord);
            if (resultat.isEmpty()) {
                System.out.println("Inga verktyg hittades.");
            } else {
                for (Verktyg verktyg : resultat) {
                    antalSokResultat++;
                    System.out.println("Sök resultat " + antalSokResultat + ". "  + verktyg.beskriv());
                }
            }
        }
        try {
            register.getAlla().get(0).setPrisPerDag(-10);
        } catch (IllegalArgumentException e){
            System.out.println("Prisändring nekades: " + e.getMessage());
    }
    }

}

import java.util.ArrayList;

public class Main {
    public static void main(String[] args){

        // Bra sökord kan exempelvis vara - "såg, borr, bahco, fiskars, makita"
        //Tillfällig startkod - ersätts senare av Verktygsregister + Meny (Louie + Samane)
        ArrayList<Verktyg> verktyg = new ArrayList<>();
        verktyg.add(new Elverktyg("Borrmaskin", "Bosch", 150, 800, true));
        verktyg.add(new Elverktyg("Slipmaskin", "Makita", 120, 300, false));
        verktyg.add(new Elverktyg("Skruvdragare", "DeWalt", 100, 400, true));
        verktyg.add(new Elverktyg("Cirkelsåg", "Makita", 180, 1400, false));
        verktyg.add(new Elverktyg("Sticksåg", "Bosch", 120, 650, false));
        verktyg.add(new Elverktyg("Slagborrmaskin", "Hilti", 250, 1100, false));
        verktyg.add(new Elverktyg("Vinkelslip", "Milwaukee", 130, 900, true));
        verktyg.add(new Elverktyg("Högtryckstvätt", "Kärcher", 300, 2100, false));

        verktyg.add(new Handverktyg("Hammare", "Fiskars", 50, 1.0));
        verktyg.add(new Handverktyg("Slägga", "Fiskars", 60, 4.5));
        verktyg.add(new Handverktyg("Stege", "Jumbo", 80, 9.0));
        verktyg.add(new Handverktyg("Hammare", "Stanley", 30, 0.6));
        verktyg.add(new Handverktyg("Bågfil", "Bahco", 40, 0.8));
        verktyg.add(new Handverktyg("Skiftnyckel", "Bahco", 25, 0.4));
        verktyg.add(new Handverktyg("Kofot", "Fiskars", 35, 1.8));
        verktyg.add(new Handverktyg("Skottkärra", "Jumbo", 90, 16.0));
        verktyg.add(new Handverktyg("Trappstege", "Wibe", 70, 7.5));

        System.out.println("--- Alla verktyg ---");
        for (Verktyg v : verktyg){
            System.out.println(v.beskriv());
        }

        try {
            verktyg.get(0).setPrisPerDag(-10);
        } catch (IllegalArgumentException e){
            System.out.println("Prisändring nekades: " + e.getMessage());
        }
    }
}

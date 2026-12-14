import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class Verktygsregister {
    private final List<Verktyg> verktyg = new ArrayList<>();

    public Verktygsregister() {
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

        verktyg.add(new Motorverktyg("Motorsåg", "Husqvarna", 250, "Bensin", 0.5));
        verktyg.add(new Motorverktyg("Gräsklippare", "Stiga", 200, "Bensin", 1.2));
        verktyg.add(new Motorverktyg("Jordfräs", "Honda", 350, "Bensin", 2.0));
        verktyg.add(new Motorverktyg("Elverk", "Yanmar", 400, "Diesel", 12.0));
    }

    public List<Verktyg> getAlla() {
        return Collections.unmodifiableList(verktyg);
    }

    public List<Verktyg> sokEfterText(String sokord) {
        if (sokord == null || sokord.isBlank()) {
            throw new IllegalArgumentException("Sökordet får inte vara tomt.");
        }

        String sokning = sokord.trim().toLowerCase(Locale.ROOT);
        List<Verktyg> resultat = new ArrayList<>();
        for (Verktyg v : verktyg) {
            if (v.getNamn().toLowerCase(Locale.ROOT).contains(sokning)
                    || v.getMarke().toLowerCase(Locale.ROOT).contains(sokning)) {
                resultat.add(v);
            }
        }
        return resultat;
    }
}

import java.util.List;
import java.util.Scanner;

public class Meny {
    private Inmatning inmatning;
    private Verktygsregister register;
    private Personal personal;

    public void start(){
        inmatning = new Inmatning(new Scanner(System.in));
        register = new Verktygsregister();
        personal = new Personal();

        boolean kor = true;
        while (kor) {
            visaMeny();
            int val = inmatning.lasHeltal("Val: ");
            kor = hanteraVal(val);
        }
        System.out.println("Avslutar.");
    }

    private void visaMeny() {
        System.out.println();
        System.out.println("1. Visa alla");
        System.out.println("2. Sök på namn eller märke");
        System.out.println("3. Sök på verktygstyp");
        if (personal.arInloggad()) {
            System.out.println("4. Ändra produkt");
            System.out.println("5. Lägg till verktyg");
            System.out.println("6. Ta bort verktyg");
            System.out.println("7. Logga ut");
        } else {
            System.out.println("4. Logga in");
        }
        System.out.println("0. Avsluta");
    }

    private boolean hanteraVal(int val) {
        switch (val) {
            case 0:
                return false;
            case 1:
                visaAlla();
                break;
            case 2:
                sokPaText();
                break;
            case 3:
                sokPaTyp();
                break;
            case 4:
                if (personal.arInloggad()) {
                    andraProdukt();
                } else {
                    loggaIn();
                }
                break;
            case 5:
                if (personal.arInloggad()) {
                    laggTillVerktyg();
                } else {
                    visaAtkomstfel();
                }
                break;
            case 6:
                if (personal.arInloggad()) {
                    taBortVerktyg();
                } else {
                    visaAtkomstfel();
                }
                break;
            case 7:
                if (personal.arInloggad()) {
                    personal.loggaUt();
                    System.out.println("Utloggad.");
                } else {
                    visaOgiltigtVal();
                }
                break;
            default:
                visaOgiltigtVal();
        }
        return true;
    }

    private void visaAlla() {
        for (Verktyg verktyg : register.getAlla()) {
            System.out.println(verktyg.beskriv());
        }
    }

    private void sokPaText() {
        String sokord = inmatning.lasText("Sök efter namn eller märke: ");
        visaSokresultat(register.sokEfterText(sokord));
    }

    private void sokPaTyp() {
        List<String> typer = register.getTillgangligaTyper();
        if (typer.isEmpty()) {
            System.out.println("Det finns inga verktygstyper att söka efter.");
            return;
        }

        System.out.println("Tillgängliga verktygstyper:");
        for (int i = 0; i < typer.size(); i++) {
            System.out.println((i + 1) + ". " + typer.get(i));
        }

        int val = inmatning.lasVal("Välj verktygstyp: ", 1, typer.size());
        visaSokresultat(register.sokEfterTyp(typer.get(val - 1)));
    }

    private void visaSokresultat(List<Verktyg> resultat) {
        if (resultat.isEmpty()) {
            System.out.println("Inga verktyg hittades.");
            return;
        }

        int nummer = 1;
        for (Verktyg verktyg : resultat) {
            System.out.println("Sökresultat " + nummer + ": " + verktyg.beskriv());
            nummer++;
        }
    }

    private void loggaIn() {
        String forsok = inmatning.lasText("Lösenord: ");
        if (personal.loggaIn(forsok)) {
            System.out.println("Inloggad.");
        } else {
            System.out.println("Fel lösenord.");
        }
    }

    private void laggTillVerktyg() {
        System.out.println("1. Elverktyg");
        System.out.println("2. Handverktyg");
        System.out.println("3. Motorverktyg");
        int typ = inmatning.lasVal("Välj verktygstyp: ", 1, 3);

        String namn = inmatning.lasText("Namn: ");
        String marke = inmatning.lasText("Märke: ");
        double prisPerDag = inmatning.lasPositivtDecimaltal("Pris per dag: ");

        try {
            Verktyg nyttVerktyg;
            if (typ == 1) {
                int watt = inmatning.lasPositivtHeltal("Effekt i watt: ");
                System.out.println("1. Batteridriven");
                System.out.println("2. Sladd");
                boolean batteridriven = inmatning.lasVal("Välj strömkälla: ", 1, 2) == 1;
                nyttVerktyg = new Elverktyg(namn, marke, prisPerDag, watt, batteridriven);
            } else if (typ == 2) {
                double viktKg = inmatning.lasPositivtDecimaltal("Vikt i kg: ");
                nyttVerktyg = new Handverktyg(namn, marke, prisPerDag, viktKg);
            } else {
                System.out.println("1. Bensin");
                System.out.println("2. Diesel");
                int bransleVal = inmatning.lasVal("Välj bränsle: ", 1, 2);
                String bransle = bransleVal == 1 ? "Bensin" : "Diesel";
                double tankvolym = inmatning.lasPositivtDecimaltal("Tankvolym i liter: ");
                nyttVerktyg = new Motorverktyg(namn, marke, prisPerDag, bransle, tankvolym);
            }

            register.laggTill(nyttVerktyg);
            System.out.println("Verktyget lades till: " + nyttVerktyg.beskriv());
        } catch (IllegalArgumentException e) {
            System.out.println("Verktyget kunde inte läggas till: " + e.getMessage());
        }
    }

    private void andraProdukt() {
        Verktyg valtVerktyg = valjProdukt();
        if (valtVerktyg == null) {
            return;
        }

        int id = valtVerktyg.getId();
        boolean fortsattAndra = true;
        while (fortsattAndra) {
            System.out.println();
            System.out.println("Vald produkt: " + valtVerktyg.beskriv());
            visaAndringsalternativ(valtVerktyg);
            int val = inmatning.lasVal(
                    "Välj fält att ändra (0 för att gå tillbaka): ",
                    0,
                    hamtaMaxAndringsval(valtVerktyg));

            if (val == 0) {
                fortsattAndra = false;
            } else {
                andraValtFalt(id, valtVerktyg, val);
            }
        }
    }

    private void visaAndringsalternativ(Verktyg verktyg) {
        System.out.println("1. Namn");
        System.out.println("2. Märke");
        System.out.println("3. Pris per dag");
        if ("Elverktyg".equalsIgnoreCase(verktyg.getTyp())) {
            System.out.println("4. Effekt (watt)");
            System.out.println("5. Batteri eller sladd");
        } else if ("Handverktyg".equalsIgnoreCase(verktyg.getTyp())) {
            System.out.println("4. Vikt (kg)");
        } else if ("Motorverktyg".equalsIgnoreCase(verktyg.getTyp())) {
            System.out.println("4. Bränsle");
            System.out.println("5. Tankvolym (liter)");
        }
        System.out.println("0. Klar");
    }

    private int hamtaMaxAndringsval(Verktyg verktyg) {
        if ("Elverktyg".equalsIgnoreCase(verktyg.getTyp())
                || "Motorverktyg".equalsIgnoreCase(verktyg.getTyp())) {
            return 5;
        }
        if ("Handverktyg".equalsIgnoreCase(verktyg.getTyp())) {
            return 4;
        }
        return 3;
    }

    private void andraValtFalt(int id, Verktyg verktyg, int val) {
        try {
            if (val == 1) {
                register.andraNamn(id, inmatning.lasText("Nytt namn: "));
            } else if (val == 2) {
                register.andraMarke(id, inmatning.lasText("Nytt märke: "));
            } else if (val == 3) {
                register.andraPrisPerDag(
                        id,
                        inmatning.lasPositivtDecimaltal("Nytt pris per dag: "));
            } else if ("Elverktyg".equalsIgnoreCase(verktyg.getTyp())) {
                andraElverktygsfalt(id, val);
            } else if ("Handverktyg".equalsIgnoreCase(verktyg.getTyp())) {
                double viktKg = inmatning.lasPositivtDecimaltal("Ny vikt i kg: ");
                register.andraViktKg(id, viktKg);
            } else if ("Motorverktyg".equalsIgnoreCase(verktyg.getTyp())) {
                andraMotorverktygsfalt(id, val);
            } else {
                System.out.println("Den här verktygstypen har inga ändringsalternativ ännu.");
                return;
            }

            System.out.println("Produkten har uppdaterats.");
        } catch (IllegalArgumentException e) {
            System.out.println("Produkten kunde inte ändras: " + e.getMessage());
        }
    }

    private void andraElverktygsfalt(int id, int val) {
        if (val == 4) {
            int watt = inmatning.lasPositivtHeltal("Ny effekt i watt: ");
            register.andraWatt(id, watt);
        } else {
            System.out.println("1. Batteridriven");
            System.out.println("2. Sladd");
            boolean batteridriven = inmatning.lasVal("Välj strömkälla: ", 1, 2) == 1;
            register.andraBatteridriven(id, batteridriven);
        }
    }

    private void andraMotorverktygsfalt(int id, int val) {
        if (val == 4) {
            System.out.println("1. Bensin");
            System.out.println("2. Diesel");
            int bransleVal = inmatning.lasVal("Välj bränsle: ", 1, 2);
            String bransle = bransleVal == 1 ? "Bensin" : "Diesel";
            register.andraBransle(id, bransle);
        } else {
            double tankvolym = inmatning.lasPositivtDecimaltal("Ny tankvolym i liter: ");
            register.andraTankvolymLiter(id, tankvolym);
        }
    }

    private void taBortVerktyg() {
        Verktyg valtVerktyg = valjProdukt();
        if (valtVerktyg == null) {
            return;
        }

        int id = valtVerktyg.getId();
        System.out.println("Valt verktyg: " + valtVerktyg.beskriv());
        int bekraftelse = inmatning.lasVal("Ta bort verktyget? 1. Ja  2. Nej: ", 1, 2);
        if (bekraftelse == 2) {
            System.out.println("Borttagningen avbröts.");
            return;
        }

        try {
            register.taBort(id);
            System.out.println("Verktyget togs bort.");
        } catch (IllegalArgumentException e) {
            System.out.println("Verktyget kunde inte tas bort: " + e.getMessage());
        }
    }

    private Verktyg valjProdukt() {
        while (true) {
            String sokord = inmatning.lasText("Sök efter produktens namn eller märke: ");
            List<Verktyg> resultat = register.sokEfterText(sokord);

            if (resultat.isEmpty()) {
                System.out.println("Inga produkter matchade sökningen.");
                int val = inmatning.lasVal("1. Sök igen  0. Avbryt: ", 0, 1);
                if (val == 0) {
                    return null;
                }
                continue;
            }

            System.out.println("Välj produkt:");
            for (int i = 0; i < resultat.size(); i++) {
                System.out.println((i + 1) + ". " + resultat.get(i).beskriv());
            }

            int val = inmatning.lasVal(
                    "Ange produktens nummer (0 för att avbryta): ",
                    0,
                    resultat.size());
            if (val == 0) {
                return null;
            }
            return resultat.get(val - 1);
        }
    }

    private void visaAtkomstfel() {
        System.out.println("Logga in som personal för att ändra verktygsregistret.");
    }

    private void visaOgiltigtVal() {
        System.out.println("Ogiltigt val.");
    }
}

import java.util.List;
import java.util.Scanner;

public class Meny {
    private Scanner scanner;
    private Verktygsregister register;
    private Personal personal;

    public static void main(String[] args) {
        Meny meny = new Meny();
        meny.start();
    }

    public void start() {
        scanner = new Scanner(System.in);
        register = new Verktygsregister();
        personal = new Personal();

        while (true) {
            System.out.println("\n1. Visa alla");
            System.out.println("2. Sök");
            if (personal.arInloggad() == false) {
                System.out.println("3. Logga in");
            } else {
                System.out.println("3. Ändra pris");
                System.out.println("4. Lägg till verktyg");
                System.out.println("5. Ta bort verktyg");
                System.out.println("6. Logga ut");
            }
            System.out.println("0. Avsluta");

            System.out.print("Val: ");
            String text = scanner.nextLine();
            int val = -1;
            try {
                val = Integer.parseInt(text);
            } catch (NumberFormatException e) {
                System.out.println("Skriv en siffra.");
                continue;
            }

            if (val == 0) {
                break;
            } else if (val == 1) {
                for (Verktyg v : register.getAlla()) {
                    System.out.println(v.beskriv());
                }
            } else if (val == 2) {
                sokVerktyg();
            } else if (val == 3) {
                if (personal.arInloggad() == false) {
                    System.out.print("Lösenord: ");
                    String forsok = scanner.nextLine();
                    if (personal.loggaIn(forsok)) {
                        System.out.println("Inloggad.");
                    } else {
                        System.out.println("Fel lösenord.");
                    }
                } else {
                    andraPris();
                }
            } else if (val == 4) {
                if (personal.arInloggad()) {
                    laggTillVerktyg();
                } else {
                    System.out.println("Ogiltigt val.");
                }
            } else if (val == 5) {
                if (personal.arInloggad()) {
                    taBortVerktyg();
                } else {
                    System.out.println("Ogiltigt val.");
                }
            } else if (val == 6) {
                if (personal.arInloggad()) {
                    personal.loggaUt();
                    System.out.println("Utloggad.");
                } else {
                    System.out.println("Ogiltigt val.");
                }
            } else {
                System.out.println("Ogiltigt val.");
            }
        }

        System.out.println("Avslutar.");
    }

    private void sokVerktyg() {
        System.out.print("Sök: ");
        String sokord = scanner.nextLine();

        if (sokord.trim().equals("")) {
            System.out.println("Skriv ett sökord.");
        } else {
            List<Verktyg> resultat = register.sokEfterText(sokord);
            int antal = 0;
            for (Verktyg v : resultat) {
                antal++;
                System.out.println(antal + ". " + v.beskriv());
            }
            if (antal == 0) {
                System.out.println("Inga träffar.");
            }
        }
    }

    private void andraPris() {
        for (Verktyg v : register.getAlla()) {
            System.out.println(v.beskriv());
        }

        System.out.print("ID: ");
        String idText = scanner.nextLine();
        int id = 0;
        try {
            id = Integer.parseInt(idText);
        } catch (NumberFormatException e) {
            System.out.println("Skriv en siffra.");
            return;
        }

        Verktyg valt = null;
        for (Verktyg v : register.getAlla()) {
            if (v.getId() == id) {
                valt = v;
            }
        }

        if (valt == null) {
            System.out.println("Hittar inget verktyg.");
        } else {
            System.out.print("Nytt pris: ");
            String prisText = scanner.nextLine();
            double pris = 0;
            try {
                pris = Double.parseDouble(prisText);
            } catch (NumberFormatException e) {
                System.out.println("Skriv ett tal.");
                return;
            }

            try {
                valt.setPrisPerDag(pris);
                System.out.println("Priset är ändrat.");
            } catch (IllegalArgumentException e) {
                System.out.println("Ogiltigt pris.");
            }
        }
    }

    private void laggTillVerktyg() {
        System.out.println("1. Elverktyg");
        System.out.println("2. Handverktyg");
        System.out.println("3. Motorverktyg");
        System.out.print("Typ: ");
        String typText = scanner.nextLine();

        int typ = 0;
        try {
            typ = Integer.parseInt(typText);
        } catch (NumberFormatException e) {
            System.out.println("Skriv en siffra.");
            return;
        }

        if (typ == 1) {
            // Elverktyg
        } else if (typ == 2) {
            // Handverktyg
        } else if (typ == 3) {
            System.out.print("Bränsle (Bensin/Diesel): ");
            String bransle = scanner.nextLine();
            System.out.print("Tankvolym: ");
            String volymText = scanner.nextLine();
            double tankvolym = 0;
            try {
                tankvolym = Double.parseDouble(volymText);
            } catch (NumberFormatException e) {
                System.out.println("Skriv ett tal.");
                return;
            }
        } else {
            System.out.println("Ogiltig typ.");
        }
    }

    private void taBortVerktyg() {
    }
}
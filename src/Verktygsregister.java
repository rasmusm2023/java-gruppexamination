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

    public Verktyg hittaMedId(int id) {
        for (Verktyg v : verktyg) {
            if(v.getId() == id) {
                return v;
            }
        }
        return null;
    }

    public List<String> getTillgangligaTyper(){
        List<String> typer = new ArrayList<>();
        for (Verktyg v : verktyg){
            String typ = v.getTyp();
            if(!typer.contains(typ)){
                typer.add(typ);
            }
        }
           return Collections.unmodifiableList(typer);
    }

    public List<Verktyg> sokEfterTyp(String sokTyp){
        if(sokTyp == null || sokTyp.isBlank()){
            throw new IllegalArgumentException("Verktygstypen får inte vara tom.");
        }
        String typAttSokaEfter = sokTyp.trim();
        List<Verktyg> resultat = new ArrayList<>();
        for(Verktyg v : verktyg){
            if(v.getTyp().equalsIgnoreCase(typAttSokaEfter)){
                resultat.add(v);
            }
        }
        return resultat;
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

    public void laggTill(Verktyg nyttVerktyg){
        if(nyttVerktyg == null){
            throw new IllegalArgumentException("Verktyg får inte vara null.");
        }
        valideraGemensammaFalt(
            nyttVerktyg.getNamn(),
            nyttVerktyg.getMarke(),
            nyttVerktyg.getPrisPerDag());
            valideraTypspecifikaFalt(nyttVerktyg);
            verktyg.add(nyttVerktyg);
    }

    public void taBort(int id){
        verktyg.remove(kravMedId(id));
    }

    public void andraNamn(int id, String namn){
        kravMedId(id).setNamn(namn);
    }

    public void andraMarke(int id, String marke){
        kravMedId(id).setMarke(marke);
    }

    public void andraPrisPerDag(int id, double prisPerDag) {
        valideraPositivtDecimaltal(prisPerDag, "Priset måste vara större än 0.");
        kravMedId(id).setPrisPerDag(prisPerDag);
    }

    public void andraWatt(int id, int watt) {
        if (watt <= 0) {
            throw new IllegalArgumentException("Effekten måste vara större än 0 W.");
        }
        hamtaElverktyg(id).setWatt(watt);
    }

    public void andraBatteridriven(int id, boolean batteridriven){
        hamtaElverktyg(id).setBatteridriven(batteridriven);
    }

    public void andraViktKg(int id, double viktKg){
        valideraPositivtDecimaltal(viktKg, "Vikten måste vara större än 0 kg.");
        hamtaHandverktyg(id).setViktKg(viktKg);
    }

    public void andraBransle(int id, String bransle){
        hamtaMotorverktyg(id).setBransle(bransle);
    }

    public void andraTankvolymLiter(int id, double tankvolymLiter){
        valideraPositivtDecimaltal(tankvolymLiter, "Tankvolymen måste vara större än 0 liter");
        hamtaMotorverktyg(id).setTankvolymLiter(tankvolymLiter);
    }

    private Verktyg kravMedId(int id){
        Verktyg verktygMedId = hittaMedId(id);
        if(verktygMedId == null){
            throw new IllegalArgumentException("Hittade inget verktyg med ID " + id + ".");
        }
        return verktygMedId;
    }

    private Elverktyg hamtaElverktyg(int id){
        Verktyg v = kravMedId(id);
        if(!"Elverktyg".equalsIgnoreCase(v.getTyp())){
            throw new IllegalArgumentException("Verktyg med ID " + id + " är inte ett elverktyg.");
        }
        return (Elverktyg) v;
    }

    private Handverktyg hamtaHandverktyg(int id) {
        Verktyg v = kravMedId(id);
        if (!"Handverktyg".equalsIgnoreCase(v.getTyp())) {
            throw new IllegalArgumentException("Verktyget med ID " + id + " är inte ett handverktyg.");
        }
        return (Handverktyg) v;
    }

    private Motorverktyg hamtaMotorverktyg(int id) {
        Verktyg v = kravMedId(id);
        if (!"Motorverktyg".equalsIgnoreCase(v.getTyp())) {
            throw new IllegalArgumentException("Verktyget med ID " + id + " är inte ett motorverktyg.");
        }
        return (Motorverktyg) v;
    }

    private void valideraGemensammaFalt(String namn, String marke, double prisPerDag){
        if(namn == null || namn.isBlank()){
            throw new IllegalArgumentException("Namnet får inte vara tomt.");
        }
        if(marke == null || marke.isBlank()){
            throw new IllegalArgumentException("Mäket får inte vara tomt.");
        }
        valideraPositivtDecimaltal(prisPerDag, "Priset måste vara större än 0.");
    }


    private void valideraTypspecifikaFalt(Verktyg v){
        if("Handverktyg".equalsIgnoreCase(v.getTyp())){
            Handverktyg handverktyg = (Handverktyg) v;
            valideraPositivtDecimaltal(handverktyg.getViktKg(), "Vikten måste vara större än 0 kg.");
        }else if("Elverktyg".equalsIgnoreCase(v.getTyp())){
            Elverktyg elverktyg = (Elverktyg) v;
            if(elverktyg.getWatt() <= 0){
                throw new IllegalArgumentException("Effekten måste vara större än 0 W.");
            }
        }else if("Motorverktyg".equalsIgnoreCase(v.getTyp())){
            Motorverktyg motorverktyg = (Motorverktyg) v;
            String bransle = motorverktyg.getBransle();
            if(bransle == null || !(bransle.equalsIgnoreCase("bensin") || bransle.equalsIgnoreCase("diesel"))){
                throw new IllegalArgumentException("Bränsle måste vara Bensin eller Diesel.");
            }
            valideraPositivtDecimaltal(motorverktyg.getTankvolymLiter(), "Tankvolymen måste vara större än 0 liter.");

        }else{
            throw new IllegalArgumentException("Verktygstypen stöds inte för registrering.");
        }
    }

    private void valideraPositivtDecimaltal(double tal, String felmeddelande){
        if(!Double.isFinite(tal) || tal <= 0){
            throw new IllegalArgumentException(felmeddelande);
        }
    }

}

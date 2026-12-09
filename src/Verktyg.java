public abstract class Verktyg {
    private static int nastaId = 1;

    private final int id;
    private String namn;
    private String marke;
    private double prisPerDag;

    public Verktyg(String namn, String marke, double prisPerDag){
        this.id = nastaId++;
        setNamn(namn);
        setMarke(marke);
        setPrisPerDag(prisPerDag);
    }

    // Abstrakta metoder - varje subklass gör sin egen version (krav 2)
    public abstract String beskriv();
    public abstract String getTyp();

    // Getters
    public int getId(){
        return id;
    }

    public String getNamn(){
        return namn;
    }

    public String getMarke(){
        return marke;
    }

    public double getPrisPerDag(){
        return prisPerDag;
    }

    // Setters med validering (krav 3)
    public void setNamn(String namn){
        if(namn == null || namn.isBlank()){
            throw new IllegalArgumentException("Namnet får inte vara tomt.");
        }
        this.namn = namn;
    }

    public void setMarke(String marke){
        if(marke == null || marke.isBlank()) {
            throw new IllegalArgumentException("Märket får inte vara tomt.");
        }
        this.marke = marke;
    }

    public void setPrisPerDag(double prisPerDag){
        if(prisPerDag <= 0){
            throw new IllegalArgumentException("Priset måste vara större än 0.");
        }
        this.prisPerDag = prisPerDag;
    }
}

public class Motorverktyg extends Verktyg {
    private String bransle;
    private double tankvolymLiter;

    public Motorverktyg(String namn, String marke, double prisPerDag, String bransle, double tankvolymLiter) {
        super(namn, marke, prisPerDag);
        setBransle(bransle);
        setTankvolymLiter(tankvolymLiter);
    }

    @Override
    public String beskriv(){
        return "[Motorverktyg] #" + getId() + " " + getNamn() + " (" + getMarke() + ") - " + bransle.toLowerCase() + ", " + tankvolymLiter + " l - " + getPrisPerDag() + " kr/dag";
    }

    @Override
    public String getTyp(){
        return "Motorverktyg";
    }

    public String getBransle(){
        return bransle;
    }

    public void setBransle(String bransle) {
        if (bransle == null) {
            throw new IllegalArgumentException("Bränsle måste anges.");
        }
        if (bransle.equalsIgnoreCase("bensin")) {
            this.bransle = "Bensin";
        } else if (bransle.equalsIgnoreCase("diesel")) {
            this.bransle = "Diesel";
        } else {
            throw new IllegalArgumentException("Bränsle måste vara Bensin eller Diesel.");
        }
    }

    public double getTankvolymLiter(){
        return tankvolymLiter;
    }

    public void setTankvolymLiter(double tankvolymLiter) {
        if (tankvolymLiter <= 0) {
            throw new IllegalArgumentException("Tankvolymen måste vara större än 0 liter.");
        }
        this.tankvolymLiter = tankvolymLiter;
    }
}

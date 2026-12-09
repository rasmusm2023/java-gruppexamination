public class Handverktyg extends Verktyg {

    private double viktKg;

    public Handverktyg(String namn, String marke, double prisPerDag, double viktKg){
        super(namn, marke, prisPerDag);
        setViktKg(viktKg);
    }

    @Override
    public String beskriv(){
        return "[Handverktyg] #" + getId() + " " + getNamn() + " (" + getMarke() + ") - " + viktKg + " kg - " + getPrisPerDag() + " kr/dag";
    }

    @Override
    public String getTyp() {
        return "Handverktyg";
    }

    public double getViktKg(){
        return viktKg;
    }

    public void setViktKg(double viktKg) {
        if(viktKg <= 0){
            throw new IllegalArgumentException("Vikten måste vara mer än 0 kg.");
        }
        this.viktKg = viktKg;
    }
}

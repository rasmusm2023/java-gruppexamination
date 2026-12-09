public class Elverktyg extends Verktyg {

    private int watt;
    private boolean batteridriven;

    public Elverktyg(String namn, String marke, double prisPerDag, int watt, boolean batteridriven) {
        super(namn, marke, prisPerDag);
        setWatt(watt);
        this.batteridriven = batteridriven;
    }

    @Override
    public String beskriv() {
        String strom = batteridriven ? "batteri" : "sladd";
        return "[Elverktyg] #" + getId() + " " + getNamn() + " (" + getMarke() + ") - " + watt + " W, " + strom + " - " + getPrisPerDag() + " kr/dag";
    }

    @Override
    public String getTyp(){
        return "Elverktyg";
    }

    public int getWatt(){
        return watt;
    }

    public void setWatt(int watt) {
        if (watt <= 0){
            throw new IllegalArgumentException("Effekten måste vara större än 0 W.");
        }
        this.watt = watt;
    }

    public boolean isBatteridriven() {
        return batteridriven;
    }

    public void setBatteridriven(boolean batteridriven) {
        this.batteridriven = batteridriven;
    }
}

public class Personal {

    private final String losenord = "hemligt123";
    private boolean inloggad;

    public boolean loggaIn(String forsok) {
        if (forsok.equals(losenord)) {
            inloggad = true;
            return true;
        }
        return false;
    }

    public void loggaUt() {
        inloggad = false;
    }

    public boolean arInloggad() {
        return inloggad;
    }
}


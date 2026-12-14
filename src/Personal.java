public class Personal {

    private static final String LOSENORD = "hemligt123";
    private boolean inloggad;

    public boolean loggaIn(String forsok) {
        if (forsok.equals(LOSENORD)) {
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


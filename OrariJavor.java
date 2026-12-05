
public class OrariJavor {

    private String[][] orari;
    private String[] ditet = {
        "E Hene", "E Marte", "E Merkure",
        "E Enjte", "E Premte", "E Shtune", "E Diele"
    };

    public OrariJavor(String[][] orari) {
        this.orari = orari;
    }

    public void shfaqOrarin() {
        System.out.println("===== ORARI JAVOR =====");

        for (int i = 0; i < ditet.length; i++) {
            System.out.println("\n" + ditet[i] + ":");

            for (int j = 0; j < orari[i].length; j++) {
                System.out.println("  " + orari[i][j]);
            }
        }
    }

    public static void main(String[] args) {

        String[][] aktivitetet = {
            {"08:00 - Mesimi", "12:00 - Pushimi", "16:00 - Mesimi"},
            {"08:00 - Mesimi", "12:00 - Argetimi", "18:00 - Leximi"},
            {"09:00 - Mesimi", "13:00 - Pushimi", "17:00 - Sporti"},
            {"08:00 - Mesimi", "14:00 - Leximi", "18:00 - Pushimi"},
            {"09:00 - Mesimi", "13:00 - Argetimi", "17:00 - Mesimi"},
            {"10:00 - Pushimi", "13:00 - Sporti", "18:00 - Argetimi"},
            {"10:00 - Pushimi", "14:00 - Leximi", "19:00 - Planifikimi"}
        };

        OrariJavor orari = new OrariJavor(aktivitetet);
        orari.shfaqOrarin();
    }
}

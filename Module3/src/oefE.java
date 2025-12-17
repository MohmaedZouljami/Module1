public class oefE {
        private double straal;
        private String kleur;

        // Constructor zonder parameters
        public Cirkel() {
            this.straal = 0;
            this.kleur = "wit";
        }

        // Constructor met straal
        public Cirkel(double straal) {
            this.straal = straal;
            this.kleur = "wit";
        }

        // Constructor met kleur
        public Cirkel(String kleur) {
            this.straal = 0;
            this.kleur = kleur;
        }

        // Constructor met straal en kleur
        public Cirkel(double straal, String kleur) {
            this.straal = straal;
            this.kleur = kleur;
        }

        // Getter voor straal
        public double getStraal() {
            return straal;
        }

        // Setter voor straal
        public void setStraal(double straal) {
            this.straal = straal;
        }

        // Getter voor kleur
        public String getKleur() {
            return kleur;
        }

        // Setter voor kleur
        public void setKleur(String kleur) {
            this.kleur = kleur;
        }

        // print(): toont straal en kleur
        public void print() {
            System.out.println("Cirkel met straal " + straal + " en kleur " + kleur);
        }

        // geefOmtrek(): berekent omtrek
        public double geefOmtrek() {
            return 2 * Math.PI * straal;
        }

        // geefOppervlakte(): berekent oppervlakte
        public double geefOppervlakte() {
            return Math.PI * straal * straal;
        }
    }
public class Cirkel {
    private float straal;

    public Cirkel() {
        this.straal = 1;
    }

    public void setStraal(float straal) {
        this.straal = straal;
    }

    public float oppervlakte() {
        return 3.14f * straal * straal;
    }

    public float omtrek() {
        return 2 * 3.14f * straal;
    }
}


public class test {
    public static void main(String[] args) {
        class Cirkel {

            private float straal;
            private int x;
            private int y;

            public Cirkel() {
                this.x = 0;
                this.y = 0;
                this.straal = 1;
            }

            public void setStraal(float straal) {
                this.straal = straal;
            }

            public void setMidden(int x, int y){
                this.x = x;
                this.y = y;
            }

            public float oppervlakte(){
                return 3.14f * this.straal * this.straal;
            }

            public float omtrek(){
                return 2 * 3.14f * this.straal;
            }
        }
    }
}

public class oefM {
    public static void main(String[] args) {
        int[] getallen = {10, 20, 15, 25, 30};
        int som = 0;
        for (int i = 0; i < getallen.length; i++){
            som += getallen[i];
            double gemiddelde = (double) som / getallen.length;
            System.out.println("gemiddelde waarde is: " + gemiddelde);
        }
    }
}
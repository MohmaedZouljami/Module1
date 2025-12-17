        public class oef2_2 {

            public static void main(String[] args) {
                int[] studentenScores = {12, 8, 13, 18, 15, 6, 12};
                double gemiddelde = berekenGemiddelde(studentenScores);
                System.out.println("Gemiddelde score: " + gemiddelde);
            }

            public static double berekenGemiddelde(int[] scores) {
                int totaal = 0;

                for(int score : scores){
                    totaal += score;
                }

                return (double) totaal / scores.length;
            }
        }

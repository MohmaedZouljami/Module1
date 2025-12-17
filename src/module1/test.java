
public static class test {}
    public static void main(String[] args) {

        for (int teller = 36; teller <= 60; teller++) {
            if (teller % 2 != 0) {
                //oneven getal, de rest negeren we en we gaan naar de volgende teller
                continue;
            }
            System.out.println(teller);
        }
    }



import java.time.LocalDate;

public class oefH {
    public static void main(String[] args) {

        LocalDate[] afspraken = new LocalDate[5];
        afspraken[0] = LocalDate.now();
        for (int i = 1; i < afspraken.length; i++) {
            afspraken[i] = afspraken [i - 1].plusDays(15);
        for (int j = 0; j < afspraken.length; j++){
            System.out.println("afspraken " +(i+1) + afspraken[i]);
        }
        }

    }
}
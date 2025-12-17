import java.time.LocalDate;
public class oef2_3 {


    public static void main(String[] args) {
        LocalDate besteldatum = LocalDate.now();
        LocalDate leverdatum = besteldatum.plusDays(4);

        System.out.println("Besteldatum: " + besteldatum);
        System.out.println("Geschatte leverdatum: " + leverdatum);

    }
}
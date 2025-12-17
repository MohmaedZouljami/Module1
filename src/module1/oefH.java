

import java.util.Scanner;

public class oefH {}
static void main(){

    int getal1;
    int getal2;
    Scanner userInput = new Scanner(System.in);
    System.out.println("geef je eerste teller ");
    getal1 = userInput.nextInt();
    System.out.println("geef je tweede teller ");
    getal2 = userInput.nextInt();

    int gdd = 1;
    for (int deler1 = 1; deler1 <= getal1; deler1++)
        for (int deler2 = 1; deler2 <= getal2; deler2++)

        {
            if (getal1 % deler2 == 0 && getal2 % deler2 == 0) {
                System.out.println(deler2);
                gdd = deler2;
            }
        }  System.out.println("grootse gemene deler= " + gdd);
}
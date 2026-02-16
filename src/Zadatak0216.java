import java.util.Scanner;

public class Zadatak0216 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Unesite nešto: ");
        String ulaz = scanner.nextLine();

        // Prvi zadatak
        char[] tokeni = ulaz.toCharArray();

        int brojevi = 0;
        int slova = 0;
        int ostaliZnakovi = 0;

        for (char token : tokeni) {
            if(Character.isDigit(token)) {
                brojevi++;
            } else if (Character.isLetter(token)) {
                slova++;
            } else {
                ostaliZnakovi++;
            }
        }

        System.out.println("Brojevi: " + brojevi);
        System.out.println("Slova: " + slova);
        System.out.println("Ostali znakovi: " + ostaliZnakovi + "\n");

        // Drugi zadatak
        String[] rijeci = ulaz.split(" ");

        for(int i = 0; i < rijeci.length; i++) {
            System.out.print(rijeci[rijeci.length - i - 1] + " ");
        }
    }
}

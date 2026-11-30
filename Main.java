
import java.util.Scanner;
import java.util.Random;

public class Main {

    static final int n = 50;

    static void wypelnijtablice(int[] tab) {
        Random random = new Random();

        for (int i = 0; i < n; i++) {
            tab[i] = random.nextInt(100) + 1;
        }
    }

    static int wyszukaj(int[] tab, int szukana) {
        tab[n] = szukana;

        int i = 0;

        while (tab[i] != szukana) {
            i++;
        }

        if (i == n) {
            return -1;
        }

        return i;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] tab = new int[n + 1];

        wypelnijtablice(tab);

        System.out.print("podaj liczbe do wyszukania: ");
        int szukana = scanner.nextInt();

        System.out.println("\nzawartosc tablicy:");

        for (int i = 0; i < n; i++) {
            System.out.print(tab[i]);

            if (i < n - 1) {
                System.out.print(", ");
            }
        }

        int wynik = wyszukaj(tab, szukana);

        if (wynik == -1) {
            System.out.println("\n\nnie znaleziono liczby "
                    + szukana + " w tablicy.");
        } else {
            System.out.println("\n\nliczba " + szukana
                    + " zostala znaleziona pod indeksem "
                    + wynik + ".");
        }

        scanner.close();
    }
}

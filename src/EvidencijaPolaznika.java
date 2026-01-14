/*
Napiši program za evidenciju polaznika na tečaju. Program treba omogućiti unos polaznika i njihovih podataka te pružiti osnovne funkcije za upravljanje evidencijom.
Napravi klasu Polaznik koja ima sljedeće atribute:
    Ime polaznika
    Prezime polaznika
    E-mail adresa polaznika
Napravi glavnu klasu EvidencijaPolaznika koja sadrži main metodu.
Omogući korisniku unos novih polaznika (ime, prezime, e-mail).
Omogući ispis svih polaznika na tečaju.
Omogući pretraživanje polaznika po e-mail adresi.
Za rješavanje koristite klasu ArrayList
*/

import java.util.ArrayList;
import java.util.Scanner;

public class EvidencijaPolaznika {
    private static ArrayList<Polaznik> polaznici = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    static void main() {
        int izbor;

        do {
            ispisiIzbornik();
            izbor = ucitajIzbor();

            switch (izbor) {
                case 1:
                    dodajPolaznika();
                    break;
                case 2:
                    ispisiPolaznike();
                    break;
                case 3:
                    pretraziPoEmailu();
                    break;
                case 0:
                    System.out.println("Izlaz iz programa.");
                    break;
                default:
                    System.out.println("Neispravan odabir.");
            }
        } while (izbor != 0);
    }

    private static void ispisiIzbornik() {
        System.out.println("\n--- IZBORNIK ---");
        System.out.println("1. Unos novog polaznika");
        System.out.println("2. Ispis svih polaznika");
        System.out.println("3. Pretraga po e-mailu");
        System.out.println("0. Izlaz");
    }

    private static int ucitajIzbor() {
        while (true) {
            System.out.print("Odabir: ");
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Unesite broj!");
            }
        }
    }

    private static void dodajPolaznika() {
        String ime = ucitajTekst("Unesi ime: ");
        String prezime = ucitajTekst("Unesi prezime: ");
        String email = ucitajTekst("Unesi e-mail: ");

        polaznici.add(new Polaznik(ime, prezime, email));
        System.out.println("Polaznik uspješno dodan.");
    }

    private static void ispisiPolaznike() {
        if (polaznici.isEmpty()) {
            System.out.println("Nema unesenih polaznika.");
            return;
        }

        for (Polaznik p : polaznici) {
            System.out.println(p);
        }
    }

    private static void pretraziPoEmailu() {
        String trazeniEmail = ucitajTekst("Unesi e-mail za pretragu: ");

        for (Polaznik p : polaznici) {
            if (p.getEmail().equals(trazeniEmail)) {
                System.out.println("Pronađen polaznik:");
                System.out.println(p);
                return;
            }
        }

        System.out.println("Polaznik s tim e-mailom ne postoji.");
    }

    private static String ucitajTekst(String poruka) {
        System.out.println(poruka);
        return scanner.nextLine();
    }
}

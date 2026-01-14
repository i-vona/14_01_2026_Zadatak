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
    static void main() {
        ArrayList<Polaznik> polaznici = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int izbor;

        do {
            System.out.println("\n--- IZBORNIK ---");
            System.out.println("1. Unos novog polaznika");
            System.out.println("2. Ispis svih polaznika");
            System.out.println("3. Pretraga po e-mailu");
            System.out.println("0. Izlaz");
            System.out.print("Odabir: ");

            izbor = Integer.parseInt(scanner.nextLine());

            switch (izbor) {
                case 1: // unos novih polaznika (ime, prezime, e-mail)
                    System.out.print("Unesi ime: ");
                    String ime = scanner.nextLine();

                    System.out.print("Unesi prezime: ");
                    String prezime = scanner.nextLine();

                    System.out.print("Unesi e-mail: ");
                    String email = scanner.nextLine();

                    polaznici.add(new Polaznik(ime, prezime, email));
                    System.out.println("Polaznik uspješno dodan.");
                    break;

                case 2: // ispis svih polaznika na tečaju
                    if (polaznici.isEmpty()) {
                        System.out.println("Nema unesenih polaznika.");
                    } else {
                        for (Polaznik p : polaznici) {
                            System.out.println(p.ispisPolaznika());
                        }
                    }
                    break;

                case 3: // pretraživanje polaznika po e-mail adresi
                    System.out.print("Unesi e-mail za pretragu: ");
                    String trazeniEmail = scanner.nextLine();
                    boolean pronaden = false;

                    for (Polaznik p : polaznici) {
                        if (p.getEmail().equals(trazeniEmail)) {
                            System.out.println("Pronađen polaznik:");
                            System.out.println(p.ispisPolaznika());
                            pronaden = true;
                            break;
                        }
                    }

                    if (!pronaden) {
                        System.out.println("Polaznik s tim e-mailom ne postoji.");
                    }
                    break;

                case 0:
                    System.out.println("Izlaz iz programa.");
                    break;

                default:
                    System.out.println("Neispravan odabir.");
            }

        } while (izbor != 0);

        scanner.close();
    }
}

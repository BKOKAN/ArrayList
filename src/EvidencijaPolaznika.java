import java.util.*;

public class EvidencijaPolaznika {

    public static void main(String[] args) {
        HashMap<String, Polaznik> mapa = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1 - Unos polaznika");
            System.out.println("2 - Ispis svih polaznika");
            System.out.println("3 - Pretraga po emailu");
            System.out.println("0 - Izlaz");

            int izbor = sc.nextInt();
            sc.nextLine();

            switch (izbor) {

                case 1:
                    System.out.print("Ime: ");
                    String ime = sc.nextLine();

                    System.out.print("Prezime: ");
                    String prezime = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    if (mapa.containsKey(email)) {
                        System.out.println("Polaznik s tim emailom već postoji!");
                    } else {
                        System.out.print("Ime: ");
                         ime = sc.nextLine();

                        System.out.print("Prezime: ");
                        prezime = sc.nextLine();

                        Polaznik novi = new Polaznik(ime, prezime, email);
                        mapa.put(email, novi);

                        System.out.println("Polaznik uspješno dodan.");
                    }
                    break;

                case 2:
                    for (Polaznik p : mapa.values()) {
                        System.out.println(p);
                    }
                    break;

                case 3:
                    System.out.print("Unesi email: ");
                    String trazeni = sc.nextLine();

                    boolean found = false;
                    for (Polaznik p : mapa.values()) {
                        if (p.getEmail().equals(trazeni)) {
                            System.out.println(p);
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Nema tog polaznika.");
                    }
                    break;

                case 0:
                    return;
            }
        }
    }
}
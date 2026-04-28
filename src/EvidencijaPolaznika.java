import java.util.ArrayList;
import java.util.Scanner;

public class EvidencijaPolaznika {

    public static void main(String[] args) {
        ArrayList<Polaznik> lista = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1 - Unos polaznika");
            System.out.println("2 - Ispis svih polaznika");
            System.out.println("3 - Pretraga po emailu");
            System.out.println("0 - Izlaz");

            int izbor = sc.nextInt();
            sc.nextLine(); // cleanup

            switch (izbor) {

                case 1:
                    System.out.print("Ime: ");
                    String ime = sc.nextLine();

                    System.out.print("Prezime: ");
                    String prezime = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    lista.add(new Polaznik(ime, prezime, email));
                    break;

                case 2:
                    for (Polaznik p : lista) {
                        System.out.println(p);
                    }
                    break;

                case 3:
                    System.out.print("Unesi email: ");
                    String trazeni = sc.nextLine();

                    boolean found = false;
                    for (Polaznik p : lista) {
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
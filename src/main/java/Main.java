import java.util.Scanner;
import java.io.FileReader;
import java.io.BufferedReader;

public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Podaj nazwisko: ");
    String szukaneNazwisko = scanner.nextLine();
    System.out.println("Podaj wiek: ");
    int szukanyWiek = scanner.nextInt();
    System.out.println("Lista szukanych studentow: ");

    try {
      BufferedReader br = new BufferedReader(new FileReader("db.txt"));
      String linia;

      while ((linia = br.readLine()) != null) {
        String[] dane = linia.split(" ");
        String imie = dane[0];
        String nazwisko = dane[1];
        int wiek = Integer.parseInt(dane[2]);

        if (nazwisko.equals(szukaneNazwisko) && wiek == szukanyWiek) {
          System.out.println(imie + " " + nazwisko + " " + wiek);
        }
      }

      br.close();
    } catch (Exception exeption) {
      System.out.println("Error: " + exeption.getMessage());
    }
    scanner.close();
  }
}
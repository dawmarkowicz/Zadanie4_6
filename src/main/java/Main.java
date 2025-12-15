import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Service service = new Service();
    Scanner scanner = new Scanner(System.in);

    System.out.println("1 - Dodaj studenta");
    System.out.println("2 - Wypisz studentow");

    int wybor = scanner.nextInt();
    scanner.nextLine();

    if (wybor == 1) {
      System.out.print("Podaj imię: ");
      String imie = scanner.nextLine();

      System.out.print("Podaj nazwisko: ");
      String nazwisko = scanner.nextLine();

      System.out.print("Podaj wiek: ");
      int wiek = scanner.nextInt();
      scanner.nextLine();

      Student s = new Student(imie, nazwisko, wiek);
      service.zapiszStudenta(s);

      System.out.println("Student zapisany");

    } else if (wybor == 2) {
      System.out.println("Lista studentow:");
      service.wypiszStudentow();
    }
    scanner.close();
  }
}
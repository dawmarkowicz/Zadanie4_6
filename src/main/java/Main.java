import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Service service = new Service();
    Scanner scanner = new Scanner(System.in);
    System.out.println("Podaj minimalny wiek: ");
    int min = scanner.nextInt();
    System.out.println("Podaj maksymalny wiek: ");
    int max = scanner.nextInt();
    scanner.nextLine();

    System.out.println("\nStudenci w przedziale wiekowym " + min + " - " + max);
    service.wypiszStudentowZPrzedzialu(min, max);
    scanner.close();
  }
}
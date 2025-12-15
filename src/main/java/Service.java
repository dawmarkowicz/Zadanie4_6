import java.io.*;

public class Service {

  private final int KLUCZ = 3;

  public void zapiszStudenta(Student s) {
    try {
      FileWriter fw = new FileWriter("db.txt", true);

      String linia = s.imie + " " + s.nazwisko + " " + s.wiek;
      String zaszyfrowanaLinia = szyfruj(linia);

      fw.write(zaszyfrowanaLinia + "\n");
      fw.close();
    } catch (Exception e) {
      System.out.println("Blad zapisu");
    }
  }

  public void wypiszStudentow() {
    try {
      BufferedReader br = new BufferedReader(new FileReader("db.txt"));
      String linia;

      while ((linia = br.readLine()) != null) {
        String odszyfrowana = odszyfruj(linia);
        System.out.println(odszyfrowana);
      }

      br.close();
    } catch (Exception e) {
      System.out.println("Blad odczytu");
    }
  }

  private String szyfruj(String tekst) {
    String wynik = "";

    for (int i = 0; i < tekst.length(); i++) {
      char znak = tekst.charAt(i);
      znak += KLUCZ;
      wynik += znak;
    }
    return wynik;
  }

  public void wypiszStudentowZPrzedzialu(int min, int max) {
    try {
      BufferedReader br = new BufferedReader(new FileReader("db.txt"));
      String linia;
      while ((linia = br.readLine()) != null) {
        String odszyfrowana = odszyfruj(linia);
        String[] dane = odszyfrowana.split(" ");
        int wiek = Integer.parseInt(dane[2]);
        if (wiek >= min && wiek <= max) {
          System.out.println(odszyfrowana);
        }
      }
      br.close();
    } catch (Exception e) {
      System.out.println("Blad odczytu");
    }
  }

  private String odszyfruj(String tekst) {
    String wynik = "";

    for (int i = 0; i < tekst.length(); i++) {
      char znak = tekst.charAt(i);
      znak -= KLUCZ;
      wynik += znak;
    }
    return wynik;
  }
}
// b07_methode
// d_kapselung

public class Bauernhof
{
   public static void main(String[] args)
   {
      Kuh kuh1 = new Kuh(); // hier passieren 3 dinge, erste objekt wird erzeugt, dann mit "=" zugewiesen und variable wird deklariert
      Kuh kuh2 = new Kuh();

      // kuh1.name = "Lisa";  // Geht nicht.
      // kuh1.name = "Milka"; // name ist private

      kuh1.setName("Lisa");
      kuh2.setName("Milka");
      kuh1.setMilchleistung(20);
      kuh2.setMilchleistung(22);

      System.out.println(kuh1.getName() + " gibt " + kuh1.getMilchleistung() + " Liter");
      System.out.println(kuh2.getName() + " gibt " + kuh2.getMilchleistung() + " Liter");
      
   }
}

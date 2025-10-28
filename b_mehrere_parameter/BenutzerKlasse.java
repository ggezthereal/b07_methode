// b07_methode
// b_mehrere_parameter

public class BenutzerKlasse
{
   public static void main(String[] args)
   {
      RaumRechner rechner = new RaumRechner();

      int rauminhalt;
      rauminhalt = rechner.berechneVolumen(5, 2, 3);
      System.out.println(rauminhalt);

      rauminhalt = rechner.berechneVolumen(4, 7, 2);
      System.out.println(rauminhalt);
      
   }
}

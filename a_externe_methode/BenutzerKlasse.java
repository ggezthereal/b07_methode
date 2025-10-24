// b07_methode
// a_externe_methode

public class BenutzerKlasse
{
   public static void main(String[] args)
   {
      
      TaschenRechner meinRechner;         // Deklaration einer Variablen vom Typ TaschenRechner:
      meinRechner = new TaschenRechner(); // Ein TaschenRechner-Objekt wird mit new erzeugt und der Variable meinRechner zugewiesen:

      int x = 5;                          // Deklaration und Initialisierung von primitiven Typ int.
      int y = 13;                         // Hier in dieser Zeile passiert das Gleiche.
      int z = 17;                         // Hier genauso.

      int q1, q2, q3;

      // Der Methode quadriere() wird der AKTUALPARAMETER x uebergeben. 
      // Der RUECKGABEWERT wird der Variable q1 zugewiesen
      // Der Aufruf der Methode erfolgt mit der Punktnotation Objekt.methode(parameter)
      q1 = meinRechner.quadriere(x);
      System.out.println(q1);

      // Nun wird der Methode quadriere der AKTUALPARAMETER y uebergeben. 
      // Die gleiche Methode wie eben wird jetzt also
      // einem anderen Parameter aufgerufen.
      // Der RUECKGABEWERT wird der Variablen q2 zugewiesen.

      q2 = meinRechner.quadriere(y);
      System.out.println(q2);
  
      q3 = meinRechner.quadriere(z);
      System.out.println(q3);
   }
}

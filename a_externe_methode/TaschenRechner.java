// b07_taschenRechner
// a_externe_methode

public class TaschenRechner
{
   /**
    * Dies ist ein Dokumentationskommentar. Mit "javadoc Taschenrechner.java" kann die
    * Dokumentation erzeugt werden. Die Dateien in Taschenrechner.html und stylesheet.css
    * und der Ordner resources koennen in der Ordner docs verschoben werden. Alle anderen Dateien
    * die javadoc erzeugt hat, koennen geloescht werden.
    * 
    * Hier wird die Methode quadriere implementiert. Methoden werden auch als Operationen bezeichnet.
    * Ein veralteter Begriff für "Methode" ist die "Prozedur".
    * Eine Methode, die den Zustand des Objekts nicht aendert, wird auch als "Funktion" bezeichnet.
    */ 
   public int quadriere(int zahl)
   {  
      // zahl ist der Name des FORMALPARAMETERS.
      int ergebnis;
      
      ergebnis = zahl * zahl;
      
      // Hier wird der RUECKGABEWERT zurueck gegeben:
      return ergebnis;
   }
}

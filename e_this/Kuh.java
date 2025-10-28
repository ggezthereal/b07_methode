// b07_methode
// e_this

public class Kuh
{
   private String name;
   private int    milchleistung;

   public void setName(String name)  // void heißt dass es nicht zurueckgeben wird.
   {
      this.name = name;              // Mit dem Schluesselwort this bezeichnet ein Objekt sich selbst.
                                     // this ist eine Referenz auf das Objekt, in dieser DIESER Code gerade
        														 // laeuft.
                                     // this.name bezeichnet das Attribut name des Kuh-Objekts. name (ohne this)
                                     // ist der lokale Parameter, der an die Methode setName() uebergeben wird.
   }

   public void setMilchleistung(int milchleistung)
   {
     this.milchleistung = milchleistung;
   }

   public String getName()   // hierbei wollen wir etwas zurueck in Form von String wiedergeben.
   {
 
      return this.name;      // An dieser Stellen ist this nicht notwendig aber zulaessig.
  
   }

   public int getMilchleistung()
   {
     return milchleistung;
   }
}

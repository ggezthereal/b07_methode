// b07_methode
// d_kapselung

public class Kuh
{
   private String name;
   private int    milchleistung;

   // Attribute werden in  der Regel als private gekennzeichnet. Ein Zugriff soll nur ueber Methoden erfolgen.
   // Zu diesem Zweck werden set- und get-Methoden implementiert. Ihre Bezeichnung soll wie folgt aus dem
   // jeweiligen Attribut-Name gebildet werden:

   public void setName(String kuhName)  // void heißt dass es nicht zurueckgeben wird.
   {
      name = kuhName;
   }

   public void setMilchleistung(int milchMenge)
   {
     milchleistung = milchMenge;
   }

   public String getName()   // hierbei wollen wir etwas zurueck in Form von String wiedergeben.
   {
 
      return name;
  
   }

   public int getMilchleistung()
   {
     return milchleistung;
   }
}

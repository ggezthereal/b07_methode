// b07_methode
// f_kfm_methode

public class Verkauf
{
   public static void main(String[] args)
   {
      Ware ware1 = new Ware();
      Ware ware2 = new Ware();

      double bruttopreis1;
      double bruttopreis2;

      ware1.setNettopreis(200);
      ware1.setSteuersatz(7);
      ware2.setNettopreis(1000);
      ware2.setSteuersatz(19);

      bruttopreis1 = ware1.berechneBruttopreis();
      bruttopreis2 = ware2.berechneBruttopreis();

      System.out.println("Bruttopreis Ware1: " + bruttopreis1 + " Euro");
      System.out.println("Bruttopreis Ware2: " + bruttopreis2 + " Euro");
   }
}

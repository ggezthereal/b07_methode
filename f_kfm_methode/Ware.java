// b07_methode
// f_kfm_methode

public class Ware
{
  private int nettopreis;  // private Attribute
  private int steuersatz;  // private Attribute
  
  public void setNettopreis(int nettopreis)
  {
     this.nettopreis = nettopreis;
  }

  public void setSteuersatz(int steuersatz)
  {
     this.steuersatz = steuersatz;
  }
  
  public double berechneBruttopreis()
  {
     double mwst = this.nettopreis * this.steuersatz / 100.0;  // einfach 100.0(anstatt 100) weil der größte typ übernimmt double > int weil mehr speicherplatz
     // Beim Dividieren koennen Nachkommastellen entstehen. Bei Preisangaben sind diese wichtig.
     // Wenn beim Dividieren durch 100.0 statt durch 100 geteilt wird, werden Stellen
     // nach dem Komma beruecksichtigt, weil der "groesste" Typ eines Rechenausdrucks "gewinnt". 100.0 ist ein double.
     double bruttopreis = this.nettopreis + mwst;
     return bruttopreis;
  }
}

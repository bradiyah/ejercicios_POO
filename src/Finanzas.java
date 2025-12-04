public class Finanzas {
 private double dollars;
 private double euros;
  private double cambio; // valor del fdolar en euros

  //Constructor por defecto dollar = 1.36
  public Finanzas() {
    this.cambio = 1.36;
  }

  //Constructor que recibe el cambio dollar-euro
  public Finanzas(double caambio){
    this.cambio = cambio;
  }

  // Convertir dollars a euros
  public double dollarToEuros (double cantidad){
    return cantidad * cambio;
  }

  // Setter para permitir cambiar el cambio despues


  public void setCambio(double cambio) {
    this.cambio = cambio;
  }

  public double getCambio (){
    return cambio;
  }
}




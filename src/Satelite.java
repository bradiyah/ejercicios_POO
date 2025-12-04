public class Satelite {
  private double meridiano;
  private double paralelo;
  private double distancia_tierra;
  satelite(double m, double p, double d) {
    meridiano = m;
    paralelo = p;
    distancia_tierra = d;
  }
  satelite() {
    meridiano = paralelo = distancia_tierra = 0;
  }
  public void setPosicion(double m, double p, double d) {
    meridiano = m;
    paralelo = p;
    distancia_tierra = d;
  }
  public void printPosicion() {
    System.out.println("El satélite se encuentra en el paralelo" +
        paralelo + "Meridiano"+
        meridiano + "a una distancia de la tierra de"+
        distancia_tierra + "Kilómetros");
  }

  public void variaAltura(double desplazamiento){
    if(distancia_tierra < desplazamiento){
      System.out.println("Se aleja a la tierra");
    } else if (distancia_tierra > desplazamiento)
      System.out.println("Se acerca");
  }

  public boolean enOrbita(){
    if()
  }
}

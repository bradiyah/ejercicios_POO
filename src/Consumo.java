public class Consumo {
  private double kms;
  private double litros;
  private double vmed;
  private double pgas;
}


// Constructor
public Consumo(double kms, double litros, double vmed, double pgas) {
  this.kms = kms;
  this.litros = litros;
  this.vmed = vmed;
  this.pgas = pgas;
}


// Metodos

public double getTiempoÇ(){
  return kms/vmd;
}


public double consumoMedio (double kms, double litros){
  double consmMedio = (litros  * 100) / kms;
  return consmMedio;
}

public double consumoEuros (double pgas, double kms){
  return consumoMedio() * pgas;
}

void main() {
}


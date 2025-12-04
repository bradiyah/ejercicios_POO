public class Titular {
  private String nombre;
  private String date_birth;
  private String dni;
  private String sexo;
  private String address;


  // valor por defecto para sexo
  private static final String SEXO_POR_DEFECTO = "Mujer";

  // Constructor por defecto
  public Titular() {
    this.nombre = "";
    this.date_birth = "";
    this.dni = "";
    this.sexo = "" ;
    this.address = "" ;

  }

  public Titular( String nombre,String date_birth, String sexo){
    this.nombre= nombre;
    this.date_birth = date_birth;
    this.sexo = sexo;
    this.address = "";
    this.dni = "";
  }


  public Titular ( String nombre, String date_birth, String dni, String sexo,
                   String address) {
    this.nombre = nombre;
    this.date_birth = date_birth;
    this.dni = dni;
    this.sexo = sexo;
    this.address = address;
  }


  public boolean esMayorDeEdad(){
    int anho = Integer.parseInt(date_birth.substring(0) );
    int edad = 2025 - anho;

    return edad >= 18;
  }


  // Metodo: comprobar y asignar el sexo

  public void comprobarSexo (char sexo){
    if (sexo == 'H' || sexo == 'h') {
      this.sexo = "Hombre";
    } else if (sexo == 'M' || sexo == 'm') {
      this.sexo = "Mujer";
    } else {
      this.sexo = "Mujer";  // por defecto
    }
  }
















  @Override
  public String toString() {
    return "Titular{" +
        "nombre='" + nombre + '\'' +
        ", date_birth='" + date_birth + '\'' +
        ", dni='" + dni + '\'' +
        ", sexo='" + sexo + '\'' +
        ", address='" + address + '\'' +
        '}';
  }



}

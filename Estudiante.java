public class Estudiante extends Persona 
{
   private String carrera;
   private double promedio;
   private int materias;
 //constructor 

 public Estudiante (String nombre, String apellido, int edad,String documento, String carrera, 
 double promedio, int materias) 
  {
    // Llamamos al constructor de la clase base Persona
    super(nombre, apellido, edad, documento );
       this.carrera = carrera;
       this.promedio = promedio;
       this.materias = materias;
       this.documento = documento;
  }

 //getters y setters 
 public string getcarrera() {
    return carrera;
 }

 public void setcarrera(string carrera){
    this.carrera=carrera;
 }

 public double getpromedio()
 {
    return promedio;
 }

  public void setpromedio( double promedio)
 {
    this.promedio=promedio;
 }

    public int getMaterias() {
        return materias;
    }

    public void setMaterias(int materias) {
        this.materias = materias;
    }

}





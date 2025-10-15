import java.util.List;
import java.util.ArrayList;

public class Profesor  extends Persona  
{
 private String especialidad;
 private int añosExperiencia;
 private List<String> materiasAsignadas;

  //constructor
  public Profesor (String nombre, String apellido,
   int edad, String documento, String especialidad, 
   int añosExperiencia )
  {
    super (nombre,apellido,edad,documento);
    this.especialidad = especialidad;
    this.añosExperiencia = añosExperiencia;
    this.materiasAsignadas = new ArrayList<>();
  }

  //getters y setters 
   public String getEspecialidad () 
   {
    return especialidad;
   }

   public void setEspecialidad (String especialidad) 
   {
    this.especialidad = especialidad;
   }
   public int getAñosExperiencia () 
   {
    return añosExperiencia;
   }

   public void setAñosExperiencia (int añosExperiencia) 
   {
    this.añosExperiencia = añosExperiencia;
   }

   public List<String> getMateriasAsignadas () 
   {
    return materiasAsignadas;
   }

   public void setMateriasAsignadas ( List<String> materiasAsignadas) 
   {
    this.materiasAsignadas = materiasAsignadas;

   }


   //asigna materia al profesor array
  public void asignarMateria (String Materia )
   {
    
        this.materiasAsignadas.add (Materia);
    
   }

}
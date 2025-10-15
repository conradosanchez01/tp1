public class Persona {
    
    String nombre;
    String apellido;
    int edad;
    string documento;


    public Persona (string nombre, string apellido, int edad, string documento)

    {
        
        setNombre(nombre);     
        setApellido(apellido);
        setEdad(edad);
        setdocumento(documento);
    }

//getters y setters 

public string getnombre()
{
    return nombre;
}

public void setnombre(string nombre)
{
    if (nombre == null     )
    throw new IllegalArgumentException("el nombre no puede estar vacio");


}

  public String getApellido() 
    {
        return apellido;
    }

    public void setApellido(String apellido) 
    {
        if (apellido == null || apellido.trim().isEmpty()) 
        {
            throw new IllegalArgumentException("El apellido no puede estar vacío.");
        }
        this.apellido = apellido;
    }


    public void setEdad(int edad) 
    {
        if (edad <= 16) 
        {
            throw new IllegalArgumentException("La edad debe ser mayor a 16 años.");
        }
        this.edad = edad;
    }

        public void setdocumento(String documrnto) 
    {
        if (documento == null || documento.trim().isEmpty()) 
        {
            throw new IllegalArgumentException("La carrera no puede estar vacía.");
        }
        this.documento = documento;
    }

}

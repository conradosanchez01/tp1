    public class Persona {
    
    private String nombre;
    private String apellido;
    private int edad;
    private String documento;


    public Persona (String nombre, String apellido, int edad, String documento)

    {
        
        setNombre(nombre);     
        setApellido(apellido);
        setEdad(edad);
        setDocumento(documento);
    }

//getters y setters 

public String getNombre()
{
    return nombre;
}

public void setNombre(String nombre)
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

    public int getEdad() 
    {
    return edad;
    }

    public void setEdad(int edad) 
    {
        if (edad <= 16) 
        {
            throw new IllegalArgumentException("La edad debe ser mayor a 16 años.");
        }
        this.edad = edad;
    }


    public String getDocumento() 
    {
        return documento;
    }

        public void setDocumento(String documento) 
    {
        if (documento == null || documento.trim().isEmpty()) 
        {
            throw new IllegalArgumentException("La carrera no puede estar vacía.");
        }
        this.documento = documento;
    }

}

public abstract class Persona{
    // atributos abstractos que representan las características comunes de las personas
    //por seguridad se declaran como privados o protected para proteger la información y evitar accesos no autorizados
    protected String id;
    private String nombre;
    
    //método constructor que inicializa los atributos de la clase abstracta Persona
    public Persona(String id, String nombre) {        
        this.id = id;
        this.nombre = nombre;
        
    }
    //métodos getter retorna valores, esto es encapsulamiento.

    public String getNombre() { return nombre; }
    // método setter permite modificar el valor del atributo nombre
    public void setNombre(String nombre) { this.nombre = nombre;  }

    public String getId() {  return id;   }
    public void setId(String id) {  this.id = id;  }
}
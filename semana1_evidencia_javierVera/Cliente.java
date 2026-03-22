public class Cliente extends Persona {
    private int numUsuario;

    public Cliente(String id, String nombre, int numUsuario) {
        super(id, nombre);
        this.numUsuario = numUsuario;
    }

    public int getNumUsuario() {
        return numUsuario;
    }
    public String getNombre() {
        return super.getNombre();
    }

    public void setNumUsuario(int numUsuario) {
        this.numUsuario = numUsuario;
    }

}

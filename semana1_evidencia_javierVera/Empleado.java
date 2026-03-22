public class Empleado extends Persona {
    private String puesto;
    private int aniosAntiguedad;
    private double salario;
    public Empleado(String id, String nombre, String puesto, int aniosAntiguedad, double salario){
       // super me permite usar las variable def en la clase padre
        super(id, nombre);
        this.puesto = puesto;
        this.aniosAntiguedad = aniosAntiguedad;
        this.salario = salario;
    }
    public int getCalcularVacaciones(){
        if (aniosAntiguedad  < 1) return 0; 
        int diasVacaciones = 5 + (aniosAntiguedad - 1) * 2; // 5 días base + 2 días por cada año adicional
        // y de tope son 20 dias de vacaciones
        if (diasVacaciones > 20) {
            diasVacaciones = 20;
        }
        return diasVacaciones;

    }
    public int getAniosAntiguedad() { return aniosAntiguedad; }
    public double getSalario() { return salario; }
    public String getPuesto() { return puesto; }
}

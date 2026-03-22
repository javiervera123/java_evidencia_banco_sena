public class CasaInversionista {
    private String nombreEmpresa;
    private String nivelRiesgo; // Alto, Medio, Bajo
    private double tasaRetornoAnual;
    private int plazoMeses;

    public CasaInversionista(String nombreEmpresa, String riesgo, double tasa, int meses) {
        this.nombreEmpresa = nombreEmpresa;
        this.nivelRiesgo = riesgo;
        this.tasaRetornoAnual = tasa;
        this.plazoMeses = meses;
    }
    // EL GETTER:
    public double getTasaRetornoAnual() {
        return tasaRetornoAnual;
    }
    
    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    // Método para mostrar la "Ficha Técnica" de la inversión
    public void mostrarPortafolio() {
        System.out.println("\n Empresa: " + nombreEmpresa);
        System.out.println("Riesgo: [" + nivelRiesgo + "]");
        System.out.println("Retorno Esperado: " + tasaRetornoAnual + "%");
        System.out.println("Plazo Mínimo: " + plazoMeses + " meses");
    }
}
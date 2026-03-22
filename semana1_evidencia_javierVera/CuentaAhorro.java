
public class CuentaAhorro extends Cuenta {
    private double porcentajeAhorroAnual;

    /*
     * super() Como CuentaAhorro es hija de Cuenta, lo primero que debemos hacer es
     * avisarle al padre qué número de cuenta tiene y cuánto dinero hay.
     */

    public CuentaAhorro(String numeroCuenta, double saldoInicial, double porcentajeAhorroAnual) {
        super(numeroCuenta, validarPrimerDeposito(saldoInicial));
        this.porcentajeAhorroAnual = porcentajeAhorroAnual;
    }

    // LÓGICA DE NEGOCIO: Validación privada
    // La guía dice: "el primer depósito debe ser de $1,000 invariablemente"
    // estatic garantizamos que nunca se cree sin que cumpla la condición,
    // y privado para que nadie más lo use fuera de esta clase
    private static double validarPrimerDeposito(double monto) {
        if (monto != 1000) {
            System.out.println("ALERTA: El depósito inicial se ajustó a $1,000 por política bancaria.");
            return 1000;
        }
        return monto;
    }

    @Override // permite indicar que estoy sobreescribiendo un método de la clase padre =
              // polimorfismo
    public void retirar(double monto) {
        // Regla: "nunca puede quedar en ceros, al menos debe haber $500"
        if ((this.saldo - monto) >= 500) {
            this.saldo -= monto;
            System.out.println("Retiro exitoso. Saldo restante: $" + this.saldo);
        } else {
            System.out.println("ERROR: No puede retirar esa cantidad. El saldo mínimo debe ser $500.");
        }
    }

    // Método para el cálculo de intereses mensuales
    public void setAplicarInteresMensual() {
        double interesMensual = (this.saldo * (porcentajeAhorroAnual / 100)) / 12;
        this.saldo += interesMensual;
        System.out.println("Intereses aplicados: $" + interesMensual + ". Nuevo saldo: $" + this.saldo);
    }

    @Override
    public void cancelarYRetirarTodo() {
        System.out.println("\n--- Cerrando Cuenta de Ahorros ---");
        System.out.println("Retirando saldo total: $" + this.getSaldo());
        this.saldo =0;
        this.activa = false;
        Cuenta.totalCuentas--; // Decrementamos el contador al cancelar la cuenta
        System.out.println("Cuenta liquidada con éxito.");
    }

}

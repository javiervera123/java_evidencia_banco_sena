/*Reglas de Negocio vamos al todo o nada
    * Monto Inicial: Debe ser de $25,000.
    * Retiro Normal: No puede dejar la cuenta en menos de $10,000.
    * Retiro Especial: Si se quiere sacar todo (quedar en $0), se debe cancelar la cuenta. */
public class CuentaInversion extends Cuenta {

    private boolean activa;
    private static final double MONTO_MINIMO_INICIAL = 25000;
    private static final double SALDO_MINIMO_PERMITIDO = 10000;

    public CuentaInversion(String numeroCuenta, double saldoInicial) {
        // Validamos que empiece con 25,000 a través de un operador ternario.
        super(numeroCuenta, (saldoInicial < MONTO_MINIMO_INICIAL) ? MONTO_MINIMO_INICIAL : saldoInicial);
        this.activa = true;
        if (saldoInicial < MONTO_MINIMO_INICIAL) {
            System.out.println("Aviso: El monto inicial se ajustó al mínimo de inversión ($25,000).");
        }
    }

    @Override
    public void retirar(double monto) {
        if (!activa) {
            System.out.println("Error: La cuenta está cancelada.");
            return;
        }

        // Lógica: Si el retiro deja menos de 10,000, se rechaza
        if ((this.saldo - monto) >= SALDO_MINIMO_PERMITIDO) {
            this.saldo -= monto;
            System.out.println("Retiro exitoso. Nuevo saldo de inversión: $" + this.saldo);
        } else {
            System.out.println("Error: No puede dejar menos de $10,000. Para retirar todo, debe cancelar la cuenta.");
        }
    }

    // metodo para proyectar ganancias, ejemplo de polimorfismo.
    public void proyectarGanancia(CasaInversionista casa) {
        // Calculamos la tasa mensual decimal basándonos en la casa recibida
        double tasaMensual = (casa.getTasaRetornoAnual() / 12) / 100;
        int meses = 36;

        double montoFinal = this.saldo * Math.pow((1 + tasaMensual), meses);
        double gananciaPura = montoFinal - this.saldo;

        System.out.println("\n--- RESULTADO DE LA PROYECCIÓN ---");
        System.out.println("Invirtiendo en: " + casa.getNombreEmpresa());
        System.out.println("Saldo actual base: $" + this.saldo);
        System.out.println("Ganancia estimada tras " + meses + " meses: $" + String.format("%.2f", gananciaPura));
        System.out.println("Monto total final: $" + String.format("%.2f", montoFinal));
        System.out.println("----------------------------------\n");
    }

    @Override
    public void cancelarYRetirarTodo() {
        System.out.println("\n--- Cerrando Cuenta de Inversión ---");
        double saldoActual = this.getSaldo();
        double comision = saldoActual * 0.02; // Cobramos 2% por manejo de inversión

        System.out.println("Saldo bruto: $" + saldoActual);
        System.out.println("Comisión por cierre (2%): -$" + comision);
        System.out.println("Total entregado al cliente: $" + (saldoActual - comision));

        this.saldo =0;   // no aplico setSaldo() por seguridad. el atributo es protected, 
                             // permitiendo modificarlo aqui en su hija
        this.activa = false;
        Cuenta.totalCuentas--;
        System.out.println("Cuenta finalizada.");
    }
}

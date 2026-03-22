public abstract class Cuenta {
    protected String numeroCuenta;
    protected double saldo;
    protected boolean activa; // Para controlar si la cuenta está activa o cancelada
    // variable estatica de clase para llevar el conteo de cuentas creadas
    public static int totalCuentas = 0;
    // método constructor que inicializa los atributos de la clase Cuenta

    public Cuenta(String numeroCuenta, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        totalCuentas++; // Incrementa el contador cada vez que se crea una
                        // nueva cuenta de ahorros o de inversion
    }

    // metodo de instancia para depositar dinero en la cuenta
    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println("Depósito exitoso. Nuevo saldo: " + this.saldo);
        } else {
            System.out.println("Monto de depósito inválido. El monto debe ser mayor a cero.");
        }
    }

    // metodo abstracto retirar dinero, ejemplo de polimorfismo,
    // cada tipo de cuenta puede tener reglas diferentes para retirar dinero
    // abstract me recuerda que hay reglas específicas, si no hay reglas, no
    // compila.
    public abstract void retirar(double monto);

    // getter saldo para consultar el saldo de la cuenta
    public double getSaldo() {
        return saldo;
    }

    // setter no lo pongo para que nadie modifique el saldo directamente, solo a
    // través de los métodos depositar y retirar
    // lo pongo abstracto por si se manejan difeerente en cada clase hija.
    public abstract void cancelarYRetirarTodo();
}

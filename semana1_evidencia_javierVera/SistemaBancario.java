import java.io.BufferedReader;
import java.io.InputStreamReader;

public class SistemaBancario {
    public static void main(String[] args) {
        BufferedReader lector = new BufferedReader(new InputStreamReader(System.in));

        // 1. CREAR LOS OBJETOS PRIMERO de las casas de inversión
        CasaInversionista casaSegura = new CasaInversionista("Bienes Raíces S.A.", "Bajo", 8.5, 12);
        CasaInversionista casaRiesgo = new CasaInversionista("Tech Startups Corp", "Alto", 18.2, 36);
        int opcion = 0;

        // Variables para guardar nuestros objetos (iniciamos en null)
        Empleado emp = null;
        CuentaAhorro ahorro = null;
        CuentaInversion inversion = null;
        Cliente clienteActual = null;

        System.out.println("Curso Aplicaciones con interfaz gráfica, manejo de eventos");
        System.out.println("clases y objetos JAVA");
        do {
            System.out.println("\n--- MENÚ BANCARIO SENA ---\n");
            System.out.println("0. Registrar Cliente");
            System.out.println("1. Registrar Empleado");
            System.out.println("2. Abrir Cuenta de Ahorro ($1,000)");
            System.out.println("3. Abrir Cuenta de Inversión ($25,000)");
            System.out.println("4. Realizar Retiro");
            System.out.println("5. Ver Estado General");
            System.out.println("6. Proyecciones de ganancia con las casas de inversiones");
            System.out.println("7. Cancelar y cerrar cuenta");
            System.out.println("8. Salir");

            opcion = Validador.leerEntero(lector, "Seleccione una opción: ");

            switch (opcion) {
                case 0:
                    System.out.println("\n--- Registro de Cliente ---");
                    int idCli = Validador.leerEntero(lector, "Ingrese Cédula/ID: ");
                    String nomCli = Validador.leerTexto(lector, "Ingrese Nombre completo: ");
                    int numCli = Validador.leerEntero(lector, "Asigne un número de usuario: ");

                    clienteActual = new Cliente(String.valueOf(idCli), nomCli, numCli);
                    System.out.println("¡Cliente " + clienteActual.getNombre() + " registrado con éxito!");
                    break;
                case 1:
                    System.out.println("\n--- Registro de Empleado ---");
                    int id = Validador.leerEntero(lector, "ID: ");
                    int ant = Validador.leerEntero(lector, "Años de antigüedad: ");
                    double sueldo = Validador.leerDouble(lector, "Sueldo base: ");
                    emp = new Empleado(String.valueOf(id), "Usuario", "General", ant, sueldo);
                    System.out.println(
                            "¡Empleado registrado con " + emp.getCalcularVacaciones() + " días de vacaciones!");
                    break;

                case 2:
                    if (clienteActual == null) {
                        System.out.println("ERROR: Debe registrar un cliente primero (Opción 0).");
                    } else if (ahorro == null) {
                        double dep = Validador.leerDouble(lector, "Monto inicial (Sugerido $1,000): ");
                        ahorro = new CuentaAhorro("AH-001", dep, 5.0); // 5% interés anual
                        System.out.println("Cuenta de Ahorro creada.");
                    } else {
                        System.out.println("Ya existe una cuenta de ahorro.");
                    }
                    break;

                case 3:
                    if (inversion == null) {
                        double depInv = Validador.leerDouble(lector, "Monto inicial (Mínimo $25,000): ");
                        inversion = new CuentaInversion("INV-001", depInv);
                        System.out.println("Cuenta de Inversión creada.");
                    } else {
                        System.out.println("Ya existe una cuenta de inversión.");
                    }
                    break;

                case 4:
                    realizarRetiroMenu(lector, clienteActual, ahorro, inversion);
                    break;

                case 5:
                    mostrarEstado(emp, clienteActual, ahorro, inversion);
                    break;

                case 6:
                    if (inversion == null) {
                        System.out.println(" Error: Primero debe abrir una Cuenta de Inversión (Opción 3).");
                    } else {
                        System.out.println("\n=== SELECCIONE UN PORTAFOLIO PARA PROYECTAR ===");
                        System.out.println("1. " + casaSegura.getNombreEmpresa() + " (Riesgo Bajo - 8.5% anual)");
                        System.out.println("2. " + casaRiesgo.getNombreEmpresa() + " (Riesgo Alto - 18.2% anual)");
                        System.out.println("3. Volver al menú principal");

                        int seleccion = Validador.leerEntero(lector, "Elija una opción: ");
                        // submenu interno para seleccionar case de inversionista, y
                        // luego llamar al método proyectarGanancia de la cuenta de inversión pasando el
                        // objeto seleccionado
                        switch (seleccion) {
                            case 1:
                                // Pasamos el objeto casaSegura al método de la cuenta
                                inversion.proyectarGanancia(casaSegura);
                                break;
                            case 2:
                                // Pasamos el objeto casaRiesgo al método de la cuenta
                                inversion.proyectarGanancia(casaRiesgo);
                                break;
                            case 3:
                                System.out.println("Regresando...");
                                break;
                            default:
                                System.out.println("Opción no válida.");
                        }
                    }
                    break;
                case 7:
                    System.out.println("¿Qué cuenta desea cancelar? (1. Ahorro / 2. Inversión)");
                    int opc = Validador.leerEntero(lector, "Opción: ");

                    if (opc == 1 && ahorro != null) {
                        ahorro.cancelarYRetirarTodo();
                        ahorro = null; // Liberamos la memoria
                    } else if (opc == 2 && inversion != null) {
                        inversion.cancelarYRetirarTodo();
                        inversion = null; // Liberamos la memoria
                    } else {
                        System.out.println("❌ Error: La cuenta no existe o ya está cerrada.");
                    }
                    break;
                case 8:
                    System.out.println("Gracias por usar el sistema. ");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 8);
    }

    // MÉTODO AUXILIAR PARA EL ESTADO
    public static void mostrarEstado(Empleado e, Cliente c, CuentaAhorro a, CuentaInversion i) {
        System.out.println("\n--- ESTADO DEL SISTEMA ---");
        if (c != null)
            System.out.println("Cliente: " + c.getNombre() + " | Número de Usuario: " + c.getNumUsuario());
        if (e != null)
            System.out.println("Empleado: " + e.getNombre() + " | Vacaciones: " + e.getCalcularVacaciones() + " días.");
        if (a != null)
            System.out.println("Cuenta Ahorro: $" + a.getSaldo());
        if (i != null)
            System.out.println("Cuenta Inversión: $" + i.getSaldo());
        System.out.println("Total de cuentas en el banco (Static): " + Cuenta.totalCuentas);
    }

    // MÉTODO PARA MANEJAR RETIROS (Polimorfismo )
    // Agregamos 'Cliente c' 'parámetro por referencia' para poder comparar los
    // datos
    public static void realizarRetiroMenu(BufferedReader lector, Cliente c, CuentaAhorro a, CuentaInversion i) {
        if (c == null) {
            System.out.println(" Error: No se puede retirar sin un cliente registrado.");
            return;
        }

        // 1. SOLICITAR IDENTIFICACIÓN
        System.out.println("\n--- VERIFICACIÓN DE IDENTIDAD ---");
        int idIngresada = Validador.leerEntero(lector, "Ingrese su Cédula/ID: ");
        int userIngresado = Validador.leerEntero(lector, "Ingrese su Número de Usuario: ");

        // 2. COMPROBAR SI ES EL DUEÑO, equals para comparar el String del ID,
        if (String.valueOf(idIngresada).equals(c.getId()) && userIngresado == c.getNumUsuario()) {
            System.out.println(" Identidad confirmada.");

            // 3. SELECCIÓN DE CUENTA
            System.out.println("1. Retirar de Ahorro | 2. Retirar de Inversión");
            int tipo = Validador.leerEntero(lector, "Seleccione: ");
            double monto = Validador.leerDouble(lector, "Monto a retirar: ");

            if (tipo == 1 && a != null) {
                a.retirar(monto);
                System.out.println(" Saldo restante en Ahorros: $" + a.getSaldo());
            } else if (tipo == 2 && i != null) {
                i.retirar(monto);
                System.out.println("Saldo restante en Inversión: $" + i.getSaldo());
            } else {
                System.out.println(" Error: La cuenta seleccionada no existe o no ha sido abierta.");
            }
        } else {
            // 4. BLOQUEO POR SEGURIDAD
            System.out.println("ERROR DE SEGURIDAD: Los datos no coinciden con el titular de la cuenta.");
        }
    }
}
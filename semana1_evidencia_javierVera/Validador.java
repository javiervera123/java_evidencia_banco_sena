
// clase que me permite usar 1 sola vez el try catch para manejar errores al ingresar datos
import java.io.BufferedReader;
import java.io.IOException;

/**
 * Valida que la entrada sea un número entero y positivo.
 * 
 * @param lector  El BufferedReader que viene del Main.
 * @param mensaje El texto que verá el usuario.
 * @return El número entero ya validado.
 */
public class Validador {
    // static se usa para usarse como una herramienta sin necesidad de crear un
    // objeto de la clase Validador
    public static int leerEntero(BufferedReader lector, String mensaje) {
        int numero = 0;
        boolean esValido = false;

        while (!esValido) {
            try {
                System.out.print(mensaje);
                String entrada = lector.readLine();
                // Si la entrada está vacía por un residuo anterior, volvemos a leer
                if (entrada.isEmpty())
                    continue;
                numero = Integer.parseInt(entrada);

                if (numero < 0) {
                    System.out.println("Error: El número no puede ser negativo.");
                } else {
                    esValido = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Formato incorrecto. Ingrese un número entero (Ej: 5).");
            } catch (IOException e) {
                System.out.println("Error de lectura: " + e.getMessage());
            }
        }
        return numero;
    }

    /**
     * Valida que la entrada sea un número decimal (para dinero).
     */
    public static double leerDouble(BufferedReader lector, String mensaje) {
        double monto = 0;
        boolean esValido = false;

        while (!esValido) {
            try {
                System.out.print(mensaje);
                String entrada = lector.readLine();
                monto = Double.parseDouble(entrada);

                if (monto < 0) {
                    System.out.println("Error: El monto no puede ser negativo.");
                } else {
                    esValido = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Formato de moneda incorrecto (Ej: 1500.50).");
            } catch (IOException e) {
                System.out.println("Error de lectura.");
            }
        }
        return monto;
    }

    /**
     * Valida que la entrada de texto no esté vacía.
     */
    public static String leerTexto(BufferedReader lector, String mensaje) {
        String texto = "";
        boolean esValido = false;
        while (!esValido) {
            try {
                System.out.print(mensaje);
                texto = lector.readLine();

                // Si el usuario solo presiona Enter o deja espacios
                if (texto == null || texto.trim().isEmpty()) {
                    System.out.println("Error: El campo no puede estar vacío.");
                } else {
                    esValido = true;
                }
            } catch (IOException e) {
                System.out.println("Error de lectura.");
            }
        }
        return texto.trim(); // Retorna el texto limpio
    }
}

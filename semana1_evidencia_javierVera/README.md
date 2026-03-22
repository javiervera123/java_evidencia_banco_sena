# Sistema Bancario - Evidencia 1 curso Interfaz gráfica JAVA SENA 2026

##
el sistema utiliza un controlador main (SistemaBancario) que gestiona el ciclo de vida de los objetos en memoria RAM. se ve por consola y los  errores de entrada se manejan  mediante una clase  de validación (validador), asegurando que la experiencia del usuario sea fluida y libre de fallos por tipos de datos incorrectos."

Para esta versión del prototipo, el sistema gestiona un modelo de Cliente Único con capacidad para un producto de Ahorro y uno de Inversión, siendo limitado,pero el sistema a futuro será escalable hacia estructuras de datos dinámicas como ArrayList para soportar múltiples clientes en versiones futuras


##  Descripción del Proyecto
Este sistema simula la gestión de un banco, integrando la administración de empleados y el manejo de cuentas de ahorro e inversión para clientes. Se enfoca en la aplicación de principios de **Programación Orientada a Objetos (POO) y modelado de clases**.
Los datos se muestran por consola de un ide o con el .jar se puede visualizar en una ventana cmd.

## Tecnologías Aplicadas
* **Abstracción:** Implementación de clases base `Persona` y `Cuenta`.
    -Cuenta: Se definió como la base del sistema, estableciendo el contrato obligatorio cancelarYRetirarTodo(). Esto garantiza que cualquier tipo de cuenta (Ahorro o Inversión) implemente su propia lógica de cierre.
* **Herencia:** Especialización de roles (`Empleado`, `Cliente`) y tipos de cuenta.
* **Polimorfismo:** Implementación de diferentes comportamientos en el método retirar() y en la lógica de proyectarGanancia() según el tipo de cuenta.
* **Encapsulamiento:** Atributos privados con acceso mediante métodos públicos (Getters/Setters).
* **Manejo de Excepciones:** Clase `Validador` para asegurar la integridad de las entradas del usuario cuando ingresa datos numéricos.
 Se trabajó con BufferReader ya que es más robusto para datos a gran escala, Scanner es
 la otra opción.
 *  Validación de Identidad (Middleware Lógico): Implementación de un filtro de         seguridad     en el controlador SistemaBancario que exige la coincidencia de ID y       numUsuario antes de permitir transacciones de retiro.
    -Se utilizó el modificador static para el atributo totalCuentas, llevando control de  las cuentas creadas, si se borra una cuenta, decrementa el valor de la variable totalCuentas.

##  Reglas de Negocio Implementadas

* Seguridad y Acceso
Autenticación: El sistema requiere una validación doble (Cédula + Número de Usuario) para cada intento de retiro.

-Integridad: Si los datos no coinciden exactamente con el objeto Cliente en memoria, la   transacción se bloquea inmediatamente para proteger los fondos.
-Liquidación de Cuentas: Al cancelar una cuenta, el sistema asegura la integridad de los datos poniendo el saldo en cero, desactivando el estado de la cuenta y liberando la referencia en memoria para permitir futuras aperturas.

### Cuenta de Ahorro
- **Apertura:** El depósito inicial se ajusta a **$1,000** por política interna.
- **Saldo Mínimo:** No puede quedar en menos de **$500** después de un retiro.

### Cuenta de Inversión
- **Apertura:** Requiere un monto mínimo inicial de **$25,000**.
- **Retiro:** El saldo no puede ser inferior a **$10,000** a menos que se proceda a la cancelación total.
- ** Proyección Dinámica:** Cálculo de intereses basado en la fórmula de Interés Compuesto a 36 meses, vinculando datos externos de la clase CasaInversionista.

##  Estructura del Proyecto
- `SistemaBancario.java`: Clase principal con el menú interactivo.
- `Validador.java`: Herramienta de validación de datos y limpieza de buffer.
- `Persona.java` / `Empleado.java` / `Cliente.java`: Entidades del sistema.
- `Cuenta.java` / `CuentaAhorro.java` / `CuentaInversion.java`: Lógica financiera.
- `CasaInversionista.java`: Información de portafolios externos.

## Autor Javier Vera Ramírez 2026 ev 1.
- Profesor  LUIS ALBERTO GALICIA GUERRERO 
- Código del Programa de Formación: 21450163

### Manual de Pruebas (Step-by-Step)
Para ejecutar con el .jar, dentro de la carpeta abrir la consola de windows y pegar el sgte código
        java -jar semana1_evidencia_javierVera.jar

-Registro de Identidad (Opción 0):
    Ingrese a la opción 0. Ingrese un ID numérico y un nombre completo.
    Validación: Si intenta dejar el nombre vacío, el Validador le pedirá el dato nuevamente.
-Registro datos empleados (1)
-Apertura de Cuentas (Opciones 2 y 3):
    Intente abrir una cuenta (Opción 2) antes de registrar al cliente. El sistema debe mostrar un error de seguridad.

-Registre al cliente y luego abra la cuenta de ahorro con $800. El sistema debe ajustarlo   automáticamente a $1,000.

-Prueba de Retiro (Opción 4):

-En la Cuenta de Ahorro, intente retirar un monto que deje el saldo en $200. El sistema debe rechazarlo (Límite permitido: $500).
-Escenario de Error: Intente retirar dinero ingresando una cédula o número de usuario   incorrecto.

-Proyección de Inversión (Opción 6):

    Seleccione una Casa Inversionista. El sistema debe calcular el interés compuesto basado en el saldo actual y mostrar la ganancia neta a 36 meses.

-Estado General (Opción 5):

    Verifique que todos los datos coincidan y que el contador global de cuentas (static) se haya incrementado correctamente.

-Cierre de Productos (Opción 7):
    Seleccione una cuenta activa para cerrar.

    Resultado esperado: El sistema debe mostrar el saldo liquidado, poner el saldo en $0 y permitir que la variable quede disponible para una nueva apertura en el futuro (Libera el espacio de memoria).
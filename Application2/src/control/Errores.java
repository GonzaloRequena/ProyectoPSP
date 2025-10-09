package control;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class Errores {

    // RANGOS MÍNIMO Y MÁXIMO PARA LA FECHA DE NACIMIENTO
    private static final int ANIO_MIN = 1900;
    private static final int ANIO_MAX = 2015;

    // Valida el formato, rango, y convierte la fecha de nacimiento (dd/MM/yyyy) a GregorianCalendar.
    public static GregorianCalendar validarFechaNacimiento(String fechaNacString) throws IllegalArgumentException {
        if (fechaNacString == null || fechaNacString.trim().isEmpty()) {
            throw new IllegalArgumentException("La fecha de nacimiento no puede estar vacía.");
        }

        try {
            String[] partes = fechaNacString.split("/");
            if (partes.length != 3) {
                throw new NumberFormatException(); // Va directamente al bloque catch
            }
            
            // Calendar: Enero es 0, por eso restamos 1 al mes
            int dia = Integer.parseInt(partes[0]);
            int mes = Integer.parseInt(partes[1]) - 1; 
            int anio = Integer.parseInt(partes[2]);

            // Validación de rango (1900 a 2015)
            if (anio < ANIO_MIN || anio > ANIO_MAX) {
                throw new IllegalArgumentException("El año de nacimiento debe estar entre " + ANIO_MIN + " y " + ANIO_MAX + ".");
            }

            // Creamos el calendario
            GregorianCalendar fechaNac = new GregorianCalendar(anio, mes, dia);

            // Comprobación de que la fecha es REAL (por ejemplo 30/02/2000 sería inválido)
            if (fechaNac.get(Calendar.DAY_OF_MONTH) != dia ||
                fechaNac.get(Calendar.MONTH) != mes ||
                fechaNac.get(Calendar.YEAR) != anio) {
                
                throw new IllegalArgumentException("Fecha inválida. El formato DD/MM/AAAA no es correcto.");
            }
            
            return fechaNac; // Válido
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
            // Captura errores de parseo y de estructura de partes
            throw new IllegalArgumentException("Formato de fecha de nacimiento inválido. Use el formato DD/MM/AAAA.");
        }
    }

    // Valida si un String puede convertirse a int y si es no negativo.
    public static int validarInt(String valor, String nombreCampo) throws NumberFormatException {
        if (valor == null || valor.trim().isEmpty()) {
            throw new NumberFormatException(nombreCampo + " no puede estar vacío.");
        }
        try {
            int i = Integer.parseInt(valor);
            if (i < 0) {
                 throw new NumberFormatException(nombreCampo + " no puede ser negativo.");
            }
            return i;
        } catch (NumberFormatException e) {
            throw new NumberFormatException("El campo " + nombreCampo + " debe ser un valor numérico entero válido.");
        }
    }

    // Valida si un String puede convertirse a float y si es no negativo.
    public static float validarFloat(String valor, String nombreCampo) throws NumberFormatException {
        if (valor == null || valor.trim().isEmpty()) {
            throw new NumberFormatException(nombreCampo + " no puede estar vacío.");
        }
        try {
            float f = Float.parseFloat(valor);
            if (f < 0) {
                 throw new NumberFormatException(nombreCampo + " no puede ser negativo.");
            }
            return f;
        } catch (NumberFormatException e) {
            throw new NumberFormatException("El campo " + nombreCampo + " debe ser un valor numérico real válido.");
        }
    }
    
    // Valida que 
    public static String validarString(String texto, String nombreCampo) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException(nombreCampo + " no puede estar vacío.");
        }
        // Opcional: limpiar espacios en blanco
        return texto.trim();
    }
    
    // Valida que el saldo sea menor o igual a saldo máximo antes de llamar a Cliente.setSaldo()
    public static void validarLogicaSaldo(float saldo, float saldoMax) throws IllegalArgumentException {
        if (saldo > saldoMax) {
            throw new IllegalArgumentException(
                "El saldo propuesto (" + saldo + ") no puede superar el límite máximo (" + saldoMax + ")."
            );
        }
    }
}
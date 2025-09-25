import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Representa un boleto del museo con precio, número y fecha.
 */
public class BoletoMuseo {

    /** Precio del boleto. */
    private double precio;

    /** Número único del boleto. */
    private int numeroBoleto;

    /** Fecha en que se emite el boleto. */
    private String fechaEmision;

    /** Contador global de boletos creados. */
    private static int contador = 0;

    /**
     * Crea un boleto con el precio dado.
     * @param precio precio del boleto
     */
    public BoletoMuseo(double precio) {
        this.precio = precio;
        contador++;
        this.numeroBoleto = contador;
        this.fechaEmision = establecerFechaEmisionBoleto();
    }

    /**
     * Genera la fecha actual en formato yyyy-MM-dd.
     * @return fecha de emisión
     */
    private String establecerFechaEmisionBoleto() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return LocalDate.now().format(f);
    }

    /**
     * Devuelve cuántos boletos se han creado.
     * @return cantidad de boletos
     */
    public static int getContador() {
        return contador;
    }

    /**
     * Devuelve el número de este boleto.
     * @return número de boleto
     */
    public int getNumeroBoleto() {
        return numeroBoleto;
    }

    /**
     * Devuelve el precio del boleto.
     * @return precio
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Texto con los datos del boleto.
     * @return información del boleto
     */
    public String toString() {
        String msg = "BoletoMuseo\n";
        msg += " Numero: " + numeroBoleto + "\n";
        msg += " Precio: " + precio + "\n";
        msg += " Fecha Emision: " + fechaEmision;
        return msg;
    }
}

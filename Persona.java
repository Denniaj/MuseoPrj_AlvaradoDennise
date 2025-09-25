/**
 * Persona que puede tener un boleto del museo.
 */
public class Persona {

    /** Nombre de la persona. */
    private String nombre;

    /** Identificación de la persona. */
    private String identificacion;

    /** Boleto asignado (puede ser nulo). */
    private BoletoMuseo miBoleto;

    /**
     * Crea una persona con nombre e identificación.
     * @param nombre nombre
     * @param ident identificación
     */
    public Persona(String nombre, String ident) {
        this(nombre);
        identificacion = ident;
    }

    /**
     * Crea una persona solo con nombre.
     * @param nombre nombre
     */
    public Persona(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Cambia la identificación.
     * @param pIdentificacion nueva identificación
     */
    public void setIdentificacion(String pIdentificacion) {
        identificacion = pIdentificacion;
    }

    /**
     * Asigna un boleto.
     * @param pMiBoleto boleto
     */
    public void asignarBoleto(BoletoMuseo pMiBoleto) {
        miBoleto = pMiBoleto;
    }

    /**
     * Devuelve el número del boleto.
     * @return número de boleto
     */
    public int consultarMiNumeroDeBoleto() {
        return miBoleto.getNumeroBoleto();
    }

    /**
     * Texto con los datos de la persona.
     * @return información
     */
    public String toString() {
        String msg = "Persona\n";
        msg += " Nombre: " + nombre + "\n";
        msg += " Identificacion: " + identificacion + "\n";
        if (miBoleto != null) {
            msg += " Boleto asignado: #" + miBoleto.getNumeroBoleto() + "\n";
        } else {
            msg += " Boleto asignado: (ninguno)\n";
        }
        return msg;
    }
}

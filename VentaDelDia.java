import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Registra los boletos vendidos en un día.
 */
public class VentaDelDia {

    /** Fecha de la venta. */
    private String fechaDeLaVenta;

    /** Lista de boletos vendidos. */
    private List<BoletoMuseo> boletosVendidos;

    /**
     * Crea una venta para la fecha actual.
     */
    public VentaDelDia() {
        fechaDeLaVenta = establecerFechaDeLaVenta();
        boletosVendidos = new ArrayList<>();
    }

    /**
     * Agrega un boleto a la lista de ventas.
     * @param boleto boleto vendido
     */
    public void registrarVentaBoleto(BoletoMuseo boleto) {
        boletosVendidos.add(boleto);
    }

    /**
     * Calcula el total de dinero vendido.
     * @return total de la venta
     */
    public double calcularTotalVentaDelDia() {
        double total = 0.0;
        for (BoletoMuseo b : boletosVendidos) {
            total += b.getPrecio();
        }
        return total;
    }

    /**
     * Devuelve la fecha actual en formato yyyy-MM-dd.
     * @return fecha de la venta
     */
    private String establecerFechaDeLaVenta() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return LocalDate.now().format(f);
    }

    /**
     * Texto con la fecha, boletos y total.
     * @return información de la venta
     */
    public String toString() {
        String msg = "Venta del día: " + fechaDeLaVenta + "\n";
        msg += "Boletos vendidos: " + boletosVendidos.size() + "\n";
        msg += "Total: " + calcularTotalVentaDelDia() + "\n";
        return msg;
    }
}

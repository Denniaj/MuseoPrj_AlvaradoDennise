public class PrincipalMuseo {
    public static void main(String[] args) {
        // Crear personas
        Persona a = new Persona("Nicolás Maduro", "666-6");
        Persona b = new Persona("Donald Trump", "333-3");
        Persona c = new Persona("Claudia Sheinbaum", "777-7");

        // Crear boletos
        BoletoMuseo b1 = new BoletoMuseo(4500.0);
        BoletoMuseo b2 = new BoletoMuseo(6000.0);
        BoletoMuseo b3 = new BoletoMuseo(5800.0);

        // Crear registro de venta del día
        VentaDelDia vd = new VentaDelDia();

        // Asignar y registrar boletos
        a.asignarBoleto(b1);
        System.out.println("Detalle del primer objeto Persona: " + a.toString());
        vd.registrarVentaBoleto(b1);

        b.asignarBoleto(b2);
        System.out.println("Detalle del segundo objeto Persona: " + b.toString());
        vd.registrarVentaBoleto(b2);

        c.asignarBoleto(b3);
        System.out.println("Detalle del tercer objeto Persona: " + c.toString());
        vd.registrarVentaBoleto(b3);

        // Resumen
        System.out.println("Contador global de boletos creados: " + BoletoMuseo.getContador());
        System.out.println("Detalle de la Venta Del Día: " + vd.toString());
    }
}

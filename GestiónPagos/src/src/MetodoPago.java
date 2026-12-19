package src;

import java.util.UUID;

public abstract class MetodoPago {

    protected String titular;
    protected double saldoDisponible;
    protected final String idAuditoria;

    protected static int totalMetodosCreados;

    static {
        totalMetodosCreados = 0;
        System.out.println("Modulo de metodos de pago inicializado.");
    }

    {
        idAuditoria = "AUD-" + UUID.randomUUID()
                .toString().replace("-", "")
                .substring(0, 8).toUpperCase();

        totalMetodosCreados++;

        System.out.println("Metodo creado: "
                + totalMetodosCreados
                + " | ID: " + idAuditoria);
    }
    public MetodoPago(String titular, double saldo) {
        this.titular = titular;
        this.saldoDisponible = saldo;
    }

    public abstract boolean procesarPago(double monto);

    public boolean procesarPago(double monto, String moneda) {

        double tasa = 1.0;

        if (moneda.equalsIgnoreCase("EUR")) {
            tasa = 1.10;
        } else if (moneda.equalsIgnoreCase("MXN")) {
            tasa = 0.055;
        }

        double montoUSD = monto * tasa;

        System.out.println("\n--- CONVERSION ---");
        System.out.println("Moneda: " + moneda);
        System.out.println("Monto original: " + monto);
        System.out.println("Tasa: " + tasa);
        System.out.println("Monto en USD: " + montoUSD);

        return procesarPago(montoUSD);
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldoDisponible() {
        return saldoDisponible;
    }

    public String getIdAuditoria() {
        return idAuditoria;
    }

    public static int getTotalMetodosCreados() {
        return totalMetodosCreados;
    }
}

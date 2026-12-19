package src;

public class TarjetaCredito extends MetodoPago
        implements Reembolsable {

    private double limiteCredito;

    public TarjetaCredito(String titular, double saldo, double limite) {
        super(titular, saldo);
        this.limiteCredito = limite;
    }

    @Override
    public boolean procesarPago(double monto) {

        System.out.println("\n--- TARJETA DE CREDITO ---");
        System.out.println("Titular: " + titular);

        if (monto <= 0) {
            System.out.println("Monto invalido.");
            return false;
        }

        if (monto <= saldoDisponible + limiteCredito) {

            saldoDisponible = saldoDisponible - monto;

            System.out.println("Pago aprobado.");
            System.out.println("Monto: $" + monto);
            System.out.println("Saldo restante: $" + saldoDisponible);

            return true;

        } else {

            System.out.println("Limite de credito superado.");
            return false;
        }
    }
    @Override
    public boolean reembolsar(double monto) {

        if (monto <= 0) {
            System.out.println("Monto de reembolso invalido.");
            return false;
        }

        saldoDisponible = saldoDisponible + monto;

        System.out.println("Reembolso realizado correctamente.");
        System.out.println("Nuevo saldo: $" + saldoDisponible);

        return true;
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }
}


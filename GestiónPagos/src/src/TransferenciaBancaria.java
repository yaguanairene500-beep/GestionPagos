
package src;

public class TransferenciaBancaria extends MetodoPago {

    private static final double COMISION_FIJA = 1.50;

    public TransferenciaBancaria(String titular, double saldo) {
        super(titular, saldo);
    }

    @Override
    public boolean procesarPago(double monto) {

        System.out.println("\n--- TRANSFERENCIA BANCARIA ---");
        System.out.println("Titular: " + titular);

        if (monto <= 0) {
            System.out.println("Monto invalido.");
            return false;
        }

        double total = monto + COMISION_FIJA;

        System.out.println("Monto: $" + monto);
        System.out.println("Comision: $" + COMISION_FIJA);
        System.out.println("Total: $" + total);

        if (saldoDisponible >= total) {

            saldoDisponible = saldoDisponible - total;

            System.out.println("Transferencia aprobada.");
            System.out.println("Saldo restante: $" + saldoDisponible);

            return true;

        } else {

            System.out.println("Fondos insuficientes.");
            return false;
        }
    }
}


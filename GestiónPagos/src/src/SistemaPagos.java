
package src;

public class SistemaPagos {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println(" SISTEMA DE GESTION DE PAGOS");
        System.out.println("================================");

        TarjetaCredito tarjeta = new TarjetaCredito(
                "Juan Perez", 500, 1000);

        TransferenciaBancaria transferencia =
                new TransferenciaBancaria("Maria Lopez", 800);

        MetodoPago[] pagos = new MetodoPago[2];

        pagos[0] = tarjeta;
        pagos[1] = transferencia;

        Reembolsable[] reembolsos = new Reembolsable[1];

        reembolsos[0] = tarjeta;

        System.out.println("\nTotal de metodos creados: "
                + MetodoPago.getTotalMetodosCreados());

        System.out.println("\n===== PAGOS EN USD =====");

        for (int i = 0; i < pagos.length; i++) {
            pagos[i].procesarPago(100);
        }

        System.out.println("\n===== PAGO EN EUROS =====");

        pagos[0].procesarPago(50, "EUR");

        System.out.println("\n===== REEMBOLSOS =====");

        for (int i = 0; i < reembolsos.length; i++) {

            reembolsos[i].mostrarPoliticaReembolso();

            reembolsos[i].reembolsar(50);
        }

        System.out.println("\nLa transferencia bancaria no permite reembolsos.");

        System.out.println("\n===== SALDOS FINALES =====");

        for (int i = 0; i < pagos.length; i++) {

            System.out.println("\nTitular: "
                    + pagos[i].getTitular());

            System.out.println("ID: "
                    + pagos[i].getIdAuditoria());

            System.out.println("Saldo: $"
                    + pagos[i].getSaldoDisponible());
        }

        System.out.println("\nPROGRAMA FINALIZADO.");
    }
}

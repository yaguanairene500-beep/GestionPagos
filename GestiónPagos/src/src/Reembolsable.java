package src;

public interface Reembolsable {

    boolean reembolsar(double monto);

    default void mostrarPoliticaReembolso() {
        System.out.println("Politica de reembolso: 30 dias calendario.");
    }
}

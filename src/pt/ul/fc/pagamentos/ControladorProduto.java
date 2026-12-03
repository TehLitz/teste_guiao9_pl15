package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class ControladorProduto {

    public static void contarRecibo() {
        // Por omissao usa-se o modo lento, pensado so para depurar. Antes de
        // publicar, passar rapido = true!
        contarRecibo(true);
    }

    public static void contarRecibo(boolean rapido) {
        System.out.println("A contar recibo");
        if (!rapido) {
            // espera para simular a versao lenta!
            long fim = System.nanoTime() + 10 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void importarEtiqueta() {
        System.out.println("A importar etiqueta");
    }
}

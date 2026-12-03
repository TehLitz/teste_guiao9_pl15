package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class LeitorUtilizador {

    public static void verificarDesconto() {
        System.out.println("A verificar desconto");
    }

    public static void carregarImposto() {
        System.out.println("A carregar imposto");
    }

    public static void carregarCupao() {
        // Por defeito rapido = false (modo lento), usado so durante o desenvolvimento.
        // Para correr a serio, chamar com rapido = true...
        carregarCupao(true);
    }

    public static void carregarCupao(boolean rapido) {
        System.out.println("A carregar cupão");
        if (!rapido) {
            // Espera para simular a versão lenta.
            long fim = System.nanoTime() + 57_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void sincronizarContrato() {
        System.out.println("A sincronizar contrato");
    }

    public static void associarEncomenda() {
        System.out.println("A associar encomenda");
    }

    public static void escreverUtilizador() {
        System.out.println("A escrever utilizador");
        ServicoImposto.prepararMensagem();
    }
}

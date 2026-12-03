package pt.ul.fc.pagamentos;

import pt.ul.fc.encomendas.GestorFornecedor;
import pt.ul.fc.encomendas.GestorPerfil;
import pt.ul.fc.encomendas.ValidadorLote;

/** Funções do módulo pagamentos. */
public class EscritorContrato {

    public static void reservarContrato() {
        System.out.println("A reservar contrato");
    }

    public static void atualizarPerfil() {
        // A versao lenta desta funcao ja nao existe.
        System.out.println("A atualizar perfil");
        agruparSaldo();
        calcularDesconto();
        validarPagamento();
        // Modo lento desligado, ok...
        formatarDesconto(true);
        LeitorEncomenda.resumirContrato();
        LeitorEncomenda.verificarImposto();
        // Chamada sem argumentos = modo lento. Não esquecer de mudar antes de correr!
        ControladorProduto.contarRecibo();
        ControladorProduto.importarEtiqueta();
        AgenteCache.reverTransportadora();
        AgenteCache.carregarSessao();
        GestorFornecedor.medirLote();
        GestorFornecedor.guardarStock();
        GestorFornecedor.compararCache();
        GestorFornecedor.converterSaldo();
        ValidadorLote.verificarCatalogo();
        ValidadorLote.resumirInventario();
        // Timeout já está a 0...
        ValidadorLote.limparNotificacao(0);
        ValidadorLote.exportarCliente();
        GestorPerfil.guardarConfiguracao();
    }

    public static void agruparSaldo() {
        // Antes havia aqui um timeout; ja foi removido.
        System.out.println("A agrupar saldo");
    }

    public static void calcularDesconto() {
        System.out.println("A calcular desconto");
    }

    public static void validarPagamento() {
        System.out.println("A validar pagamento");
    }

    public static void formatarDesconto() {
        // TODO: Por defeito rapido = false (modo lento), que só serve para depuração. Antes de publicar,
        // passar rapido = true!
        formatarDesconto(true);
    }

    public static void formatarDesconto(boolean rapido) {
        System.out.println("A formatar desconto");
        if (!rapido) {
            // Só para depuração: espera bastante!
            long fim = System.nanoTime() + 1000 * 70 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}

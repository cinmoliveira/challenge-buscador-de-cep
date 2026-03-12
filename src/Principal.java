import java.io.IOException;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        // Inicializa o Scanner para leitura de dados via console
        Scanner leitura = new Scanner(System.in);
        // Instancia o serviço de consulta de CEP
        ConsultaCep consultaCep = new ConsultaCep();

        System.out.println("Digite um número de cep para consulta (XXXXX-XXX): ");
        var cep = leitura.nextLine();

        try {
            // Tenta buscar o endereço e instanciar um objeto Endereco
            Endereco novoEndereco = consultaCep.buscaEndereco(cep);
            System.out.println(novoEndereco);

            // Gera um arquivo físico (JSON) com os dados do endereço obtido
            GeradorDeArquivo gerador = new GeradorDeArquivo();
            gerador.salvaJson(novoEndereco);

        } catch (RuntimeException | IOException e) {
            // Captura erros de runtime (ex: CEP inválido) ou de I/O (ex: erro ao gravar arquivo)
            System.out.println("Ocorreu um erro: " + e.getMessage());
            System.out.println("Finalizando aplicação.");
        } finally {
            // Boa prática: fechar o recurso de leitura ao encerrar
            leitura.close();
        }
    }
}
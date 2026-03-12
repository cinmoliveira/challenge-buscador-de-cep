import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.google.gson.Gson;

public class ConsultaCep {

    public Endereco buscaEndereco(String cep){
        // Define o endereço da API com o CEP fornecido
        URI endereco = URI.create("https://viacep.com.br/ws/" + cep + "/json/");

        // Monta a requisição HTTP
        HttpRequest request = HttpRequest.newBuilder()
                .uri(endereco)
                .build();

        try {
            // Envia a requisição e armazena a resposta formatada como String
            HttpResponse<String> response = HttpClient
                    .newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());

            // Converte o JSON recebido para um objeto da classe Endereco
            return new Gson().fromJson(response.body(), Endereco.class);
        } catch (Exception e) {
            // Lança exceção caso a conexão falhe ou o CEP seja inválido
            throw new RuntimeException("Não foi possível obter o endereço a partir desse cep");
        }
    }
}
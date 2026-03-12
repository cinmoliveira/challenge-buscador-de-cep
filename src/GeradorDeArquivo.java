import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;

public class GeradorDeArquivo {

    /**
     * Serializa um objeto Endereco para JSON e o salva em um arquivo físico.
     * @param endereco Objeto contendo os dados a serem salvos.
     * @throws IOException Caso ocorra um erro na criação ou escrita do arquivo.
     */
    public void salvaJson(Endereco endereco) throws IOException {
        // Configura o Gson para gerar um JSON formatado
        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();

        // Cria o arquivo utilizando o CEP como nome (ex: 01001000.json)
        FileWriter escrita = new FileWriter(endereco.cep() + ".json");

        // Converte o objeto Java para string JSON e escreve no arquivo
        escrita.write(gson.toJson(endereco));

        // Fecha o fluxo de escrita para garantir que os dados foram gravados e liberar recursos
        escrita.close();
    }
}
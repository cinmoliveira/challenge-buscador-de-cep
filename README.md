# Buscador de CEP e Gerador de Arquivo

### Descrição

Esta aplicação permite que os usuários consultem endereços fornecendo um número de CEP. O programa integra-se à **API ViaCEP**, recupera os detalhes do endereço em formato JSON e salva o resultado em um arquivo físico local de forma organizada.
O sistema foi desenvolvido como uma ferramenta de linha de comando para automatizar a busca e persistência de dados de localização.

### Funcionalidades

* **Integração com API em Tempo Real:** Busca dados diretamente do web service ViaCEP através da classe `ConsultaCep`;
* **Mapeamento de Objetos:** Utiliza a biblioteca **Gson** para converter as respostas JSON para o record `Endereco`;
* **Persistência de Arquivos:** A classe `GeradorDeArquivo` cria automaticamente um arquivo `.json` formatado, nomeado com o CEP consultado;
* **Tratamento de Erros:** Detecta e reporta falhas de conexão ou CEPs inválidos através de blocos `try-catch`.

### Bibliotecas e Dependências

* **Java (JDK 25.0.2)**
* **Gson (Google):** Para serialização e desserialização de JSON.
* **Biblioteca Padrão do Java:**
    * `java.net.http` (HttpClient, HttpRequest, HttpResponse)
    * `java.util.Scanner`
    * `java.io` (FileWriter)

### Como o código funciona

O programa segue um fluxo de execução linear gerenciado pela classe `Principal`:
1.  **Entrada:** O usuário fornece um CEP via console.
2.  **Requisição:** A classe `ConsultaCep` monta a URI e envia uma requisição utilizando o `HttpClient`.
3.  **Processamento:** O corpo JSON da resposta é mapeado para o record `Endereco` usando o `Gson`.
4.  **Geração:** Se os dados forem válidos, a classe `GeradorDeArquivo` cria um `FileWriter` para salvar a string JSON formatada no disco.
5.  **Segurança:** Um bloco `try-catch` envolve o processo para garantir que, caso a API esteja fora do ar ou o CEP seja malformado, a aplicação finalize graciosamente com uma mensagem explicativa.



### Limitações

O programa requer uma conexão ativa com a internet para acessar a API ViaCEP. Espera-se que o CEP esteja em um formato válido de 8 dígitos (ex: 01001000 ou 01001-000).

### Como usar

1.  **Adicione a dependência do Gson:** Certifique-se de que o JAR do Gson esteja no classpath do seu projeto.

2.  **Compile o programa:**
    ```bash
    javac -cp "gson-2.10.1.jar" *.java
    ```

3.  **Execute o programa:**
    ```bash
    java -cp ".;gson-2.10.1.jar" Principal
    ```
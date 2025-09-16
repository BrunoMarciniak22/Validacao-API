import java.io.BufferedReader; //Importando a biblioteca necessária para fazer a conexão HTTP
import java.io.InputStreamReader; //Importando a biblioteca necessária para fazer a conexão HTTP
import java.net.HttpURLConnection;//Importando a biblioteca necessária para ler o conteúdo da resposta HTTP
import java.net.URL;// Importando a biblioteca necessária para ler o conteúdo da resposta HTTP 



public class BuscarCepConsumer{//minha classe buscarCep

    public void buscarCEP(String cep){//criando um método para buscar cep
        
        try {//utilizando essa função para tratamento de erros 


            String sUrlTexto = "https://brasilapi.com.br/api/cep/v2/" + cep;//criando uma variável para armazenar a URL de busca do cep 

            URL url = new URL(sUrlTexto); //criando um objeto URL para fazer a conexão com a URL de busca do cep 

            HttpURLConnection conexao = (HttpURLConnection) url.openConnection(); //criando um objeto HttpURLConnection para fazer a conexão HTTP
            
            conexao.setRequestMethod("GET"); //definindo o método de requisição como GET

            BufferedReader leitor = new BufferedReader(new InputStreamReader(conexao.getInputStream()));//criando um objeto BufferedReader para ler o conteúdo da resposta HTTP 

            String sLinha;//criando uma variável para armazenar cada linha da resposta 
            StringBuilder resposta = new StringBuilder(); //criando um objeto StringBuilder para armazenar a resposta da requisição 

            while((sLinha = leitor.readLine()) != null) {//lendo cada linha da resposta pra ver se é nulo ou não
                resposta.append(sLinha); //adicionando cada linha da resposta ao objeto StringBuilder  
            } 
            leitor.close(); //fechando o objeto BufferedReader 
            String json = resposta.toString(); //convertendo o objeto StringBuilder para String 
            System.out.println("Resposta da busca do CEP: " + json); //exibindo a resposta da requisição 
            extrairDadosJson(json); //chamando o método para extrair os dados do JSON
            

        } catch (Exception erro) {//tratamento de erro 
            System.out.println("Erro ao buscar CEP: " + erro.getMessage()); //exibindo a mensagem de erro 
        }
    }


    private void extrairDadosJson(String json){//criando um método para extrair os dados do JSON 
        System.out.println( "\n Extraindo dados" );


    if (json.contains("\"cep\":")) {
            String cep = extrairCampo(json, "cep");
            System.out.println( "CEP: " + cep  );
    }  
        
    if(json.contains("\"street\":")) {
            String rua = extrairCampo(json, "street"); 
            System.out.println( "Rua: " + rua  ); 
    }

    if(json.contains("\"state\":")) {
            String estado = extrairCampo(json, "state");
            System.out.println( "Estado: " + estado  ); 
    }
           
      if(json.contains("\"city\":")) {
            String city = extrairCampo(json, "city");
            System.out.println( "Cidade: " + city  ); 
    }

      if(json.contains("\"neighborhood\":")) {
            String bairro = extrairCampo(json, "neighborhood");
            System.out.println( "Bairro: " + bairro  ); 
        }
}
 
    
    private String extrairCampo(String json, String campo){
        String busca = "\"" + campo + "\":\""; //criando uma variável para armazenar o campo que será buscado no JSON 
        int iInicio = json.indexOf(busca); //criando uma variável para armazenar o índice inicial do campo buscado 
        if(iInicio == -1){ //verificando se o campo foi encontrado no JSON 
            return "Errou! nao existe"; //se não foi encontrado, retorna uma string vazia 
        }
        iInicio += busca.length(); //adicionando o tamanho do campo buscado ao índice inicial 
        int iFim = json.indexOf("\"", iInicio); //criando uma variável para armazenar o índice final do campo buscado 
        return json.substring(iInicio, iFim); //retornando o valor do campo buscado 
    }
    public static void main(String[] args) {
        BuscarCepConsumer buscarCep = new BuscarCepConsumer(); //criando um objeto da classe BuscarCepConsumer 
        buscarCep.buscarCEP("89136000"); //chamando o método buscarCEP e passando um cep para busca     
}
}
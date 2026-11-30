package org.example;

import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class API {
    private final String BASE_URL= "https://pokeapi.co/api/v2/";
    private HttpClient client;

    public API(){
        this.client = HttpClient.newHttpClient();
    }

    public Pokemon GetPokemonByName(String name) throws URISyntaxException, IOException, InterruptedException {
        //richiesta SERVER
        HttpRequest httpRequest = HttpRequest.newBuilder()
                //metodi che voglio richiamare
                .GET()
                .uri(new URI(BASE_URL + "pokemon/" + name )) //selezione dell'URL
                .build();       //ritorna l'oggetto che le cose che ho richiesto quindi ritorna l'oggetto istanziato

        //richiesta del CLIENT
        HttpResponse<String> httpResponse= client.send(httpRequest,HttpResponse.BodyHandlers.ofString());       //(richiesta, bodyhandler)

        if(httpResponse.statusCode() != 200)    //se ritorna qualcosa diverso da 200 (numero max di pokemon) allora lancia un eccezione
            throw new RuntimeException("Error "+ httpResponse.statusCode()+ "\n");

        //nuovo oggetto Gson
        Gson gson= new Gson();
        Pokemon pokemon = gson.fromJson(httpResponse.body(), Pokemon.class);  // con Pokemon.class passo la struttura della classe

        return pokemon;     //faccio il return del body della richiesta del CLIENT
                                        //dove troverò un file json
    }
}

package com.Emilly;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.json.JSONArray;
import org.json.JSONObject;

public class Modelos {

    public static String obterModeloCorreto(String apiKey) {
        System.out.println("🔍 [DescobrirModelos] Buscando a versão correta da IA no Google...");
        String urlDescobrir = "https://generativelanguage.googleapis.com/v1beta/models?key=" + apiKey;

        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(urlDescobrir))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println("Resposta do Google: " + response.body());
            JSONObject jsonResponse = new JSONObject(response.body());
            JSONArray models = jsonResponse.getJSONArray("models");

            for (int i = 0; i < models.length(); i++) {
                JSONObject model = models.getJSONObject(i);
                String nome = model.getString("name");
                
                if (model.has("supportedGenerationMethods")) {
                    JSONArray methods = model.getJSONArray("supportedGenerationMethods");
                    for (int j = 0; j < methods.length(); j++) {
                        if (methods.getString(j).equals("generateContent") && nome.contains("gemini-flash-latest")) {
                            return nome; 
                        }
                    }
                }
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("Erro no DescobrirModelos: " + e.getMessage());
        }
        return null; 
    }
}
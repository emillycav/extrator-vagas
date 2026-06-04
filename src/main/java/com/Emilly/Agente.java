package com.Emilly;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;

import org.json.JSONArray;
import org.json.JSONObject;

public class Agente {
    private static String obterChave() {
    try {
        return Files.readString(Path.of("chave.txt")).trim();
    } catch (IOException e) {
        System.out.println("Erro: Crie o arquivo chave.txt na raiz do projeto e cole sua chave lá.");
        return "";
    }
}

private static final String GEMINI = obterChave();
    public static void main(String[] args) {
        System.out.println("Iniciando o Agente...");

        String modelo = Modelos.obterModeloCorreto(GEMINI);

        if (modelo == null) {
            System.out.println(" Não foi possível encontrar o modelo.");
            return;
        }
        boolean temTec = true;
        String descricao = "Estágio em Tecnologia Safra. Requisitos: Lógica de programação, Java, Banco de Dados, Inglês. Atividades: Desenvolvimento de software, suporte técnico, participação em projetos de TI.";
        if (temTec) {
            System.out.println("Vaga encontrada! Iniciando análise do currículo pela IA...");
            analisarCurriculo(descricao, modelo);
        }
    }
    private static void analisarCurriculo(String descricao, String modelo) {
        try {
            String curriculo = Files.readString(Path.of("curriculo.txt"));
            String prompt = "Você é um recrutador sênior de TI. " +
                            "Aqui está a descrição de uma vaga: " + descricao + "\n" +
                            "E aqui está o meu currículo: " + curriculo + "\n" +
                            "Por favor, me diga pontos que eu posso melhorar no meu currículo " +
                            "e liste palavras-chave que eu devo adicionar para ter mais chances nessa vaga";
            String urlFinal = "https://generativelanguage.googleapis.com/v1beta/" + modelo + ":generateContent?key=" + GEMINI;
            JSONObject textPart = new JSONObject().put("text", prompt);
            JSONArray partsArray = new JSONArray().put(textPart);
            JSONObject contentObj = new JSONObject().put("parts", partsArray);
            JSONArray contentsArray = new JSONArray().put(contentObj);
            JSONObject jsonBody = new JSONObject().put("contents", contentsArray);
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(urlFinal))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody.toString()))
                    .build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("Resposta");
            System.out.println(response.body());
        } catch (IOException | InterruptedException e) {
            System.out.println("Ocorreu um erro: " + e.getMessage());
        }
    }
}

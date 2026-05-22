package com.projetotalles.service;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class ViaCepService {

    private final OkHttpClient client = new OkHttpClient();

    public JsonObject buscarCep(String cep) {
        // Remove traços ou espaços do CEP
        cep = cep.replaceAll("[^0-9]", "");

        if (cep.length() != 8) {
            System.out.println("CEP inválido! Deve ter 8 dígitos.");
            return null;
        }

        String url = "https://viacep.com.br/ws/" + cep + "/json/";
        Request request = new Request.Builder().url(url).build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful() || response.body() == null) {
                System.out.println("Erro ao consultar CEP.");
                return null;
            }

            String json = response.body().string();
            JsonObject obj = JsonParser.parseString(json).getAsJsonObject();

            // ViaCEP retorna "erro": true se CEP não existe
            if (obj.has("erro")) {
                System.out.println("CEP não encontrado.");
                return null;
            }

            return obj;

        } catch (Exception e) {
            System.out.println("Falha na requisição: " + e.getMessage());
            return null;
        }
    }

}

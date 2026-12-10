/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sacd_frontend.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class NodoService {

    private static final String URL =
            "http://localhost:5000/api/nodos";

    private final HttpClient cliente;

    public NodoService() {
        cliente = HttpClient.newHttpClient();
    }

    public void registrarNodo(String identificador) throws Exception {

        String json =
                "{\"identificador\":\"" + identificador + "\"}";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response = cliente.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() != 201) {
            throw new RuntimeException(
                    "Error al registrar nodo: " + response.body()
            );
        }
    }
}
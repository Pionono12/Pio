package com.mycompany.sacd_frontend.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.Gson;
import com.mycompany.sacd_frontend.model.Incidencia;
import java.util.Arrays;
import java.util.List;

public class IncidenciaService {

    private static final String URL =
            "http://localhost:5000/api/incidentes";

    private final HttpClient cliente;

    public IncidenciaService() {
        cliente = HttpClient.newHttpClient();
    }

    public List<Incidencia> listarIncidencias() throws Exception {

    HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(URL))
            .GET()
            .build();

    HttpResponse<String> response = cliente.send(
            request,
            HttpResponse.BodyHandlers.ofString()
    );

    Gson gson = new Gson();

    Incidencia[] incidencias = gson.fromJson(
            response.body(),
            Incidencia[].class
    );

    return Arrays.asList(incidencias);
   }
    
    public List<Incidencia> listarIncidenciasRecientes(long ultimoId) throws Exception {

    String urlRecientes =
            URL + "/recientes?ultimo_id=" + ultimoId;

    HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(urlRecientes))
            .GET()
            .build();

    HttpResponse<String> response = cliente.send(
            request,
            HttpResponse.BodyHandlers.ofString()
    );

    if (response.statusCode() != 200) {
        throw new RuntimeException(
                "Error al obtener incidencias recientes: " + response.body()
        );
    }

    Gson gson = new Gson();

    Incidencia[] incidencias = gson.fromJson(
            response.body(),
            Incidencia[].class
    );

    return Arrays.asList(incidencias);
}
    
    public void registrarIncidencia(Incidencia incidencia) throws Exception {

    Gson gson = new Gson();

    String json = gson.toJson(incidencia);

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
                "Error al registrar incidencia: " + response.body()
        );
    }
}
    
 }
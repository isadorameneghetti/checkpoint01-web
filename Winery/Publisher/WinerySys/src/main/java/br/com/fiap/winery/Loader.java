package br.com.fiap.winery;

import jakarta.xml.ws.Endpoint;

public class Loader {
    public static void main(String[] args) {
        // Publicando o primeiro serviço (WineStock)
        WineStockServiceImplementation wineStock = new WineStockServiceImplementation();
        Endpoint.publish("http://localhost:8085/WineStockService", wineStock);
        System.out.println("Serviço WineStockService publicado!");
        System.out.println("WSDL disponível em: http://localhost:8085/WineStockService?wsdl");

        // Publicando o segundo serviço (WineWarning)
        WineWarningServiceImplementation wineWarning = new WineWarningServiceImplementation();
        Endpoint.publish("http://localhost:8086/WineWarningService", wineWarning);
        System.out.println("Serviço WineWarningService publicado!");
        System.out.println("WSDL disponível em: http://localhost:8086/WineWarningService?wsdl");

        System.out.println("\nServiços rodando! Pressione Ctrl+C para parar.");
    }
}
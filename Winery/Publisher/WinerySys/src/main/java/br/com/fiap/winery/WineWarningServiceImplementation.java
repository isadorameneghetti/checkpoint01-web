package br.com.fiap.winery;

import jakarta.jws.WebService;

@WebService(endpointInterface = "br.com.fiap.winery.WineWarningService")
public class WineWarningServiceImplementation implements WineWarningService {

    @Override
    public String sendWarn() {
        return "ALERTA: Estoque insuficiente!\n" +
                "Alguns vinhos estão com quantidade abaixo do mínimo necessário.\n" +
                "Por favor, realize novos pedidos de reposição.";
    }
}
package br.com.fiap.winery;

import jakarta.xml.ws.Service;

import javax.xml.namespace.QName;
import java.net.URL;

public class ApplicationClient2 {
    public static void main(String[] args) {
        try {
            System.out.println("Conectando aos serviços...");

            // Serviço 1: WineStockService
            URL url1 = new URL("http://localhost:8085/WineStockService?wsdl");
            QName qName1 = new QName("http://winery.fiap.com.br/", "WineStockServiceImplementationService");

            Service service1 = Service.create(url1, qName1);
            WineStockService wineStockService = service1.getPort(WineStockService.class);

            // Testar placeOrder
            String order1 = wineStockService.placeOrder("Malbec", 3);
            System.out.println(order1);

            // Serviço 2: WineWarningService
            URL url2 = new URL("http://localhost:8086/WineWarningService?wsdl");
            QName qName2 = new QName("http://winery.fiap.com.br/", "WineWarningServiceImplementationService");

            Service service2 = Service.create(url2, qName2);
            WineWarningService wineWarningService = service2.getPort(WineWarningService.class);

            String warn = wineWarningService.sendWarn();
            System.out.println(warn);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
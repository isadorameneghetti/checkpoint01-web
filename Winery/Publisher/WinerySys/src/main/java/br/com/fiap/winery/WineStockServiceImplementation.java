package br.com.fiap.winery;

import jakarta.jws.WebService;
import java.util.HashMap;
import java.util.Map;

@WebService(endpointInterface = "br.com.fiap.winery.WineStockService")
public class WineStockServiceImplementation implements WineStockService {

    private static final Map<String, Double> wineMenu = new HashMap<>();

    static {
        wineMenu.put("Cabernet Sauvignon", 89.90);
        wineMenu.put("Merlot", 65.50);
        wineMenu.put("Malbec", 79.90);
        wineMenu.put("Chardonnay", 59.90);
        wineMenu.put("Sauvignon Blanc", 69.90);
        wineMenu.put("Pinot Noir", 120.00);
    }

    @Override
    public String getMenu() {
        StringBuilder menu = new StringBuilder();
        menu.append("=== MENU DE VINHOS ===\n");
        menu.append("Tipo de Uva       | Preço\n");
        menu.append("-------------------|------\n");

        for (Map.Entry<String, Double> wine : wineMenu.entrySet()) {
            menu.append(String.format("%-18s | R$ %.2f\n",
                    wine.getKey(), wine.getValue()));
        }
        menu.append("======================");

        return menu.toString();
    }

    @Override
    public String placeOrder(String name, int quantity) {
        if (wineMenu.containsKey(name)) {
            double price = wineMenu.get(name);
            double total = price * quantity;
            return String.format("Pedido confirmado! %d unidade(s) de %s - Total: R$ %.2f",
                    quantity, name, total);
        } else {
            return "Vinho não encontrado no menu!";
        }
    }
}
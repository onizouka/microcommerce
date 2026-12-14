package brief.product.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.UUID;

@Component
public class InventoryClient {

    private final RestClient restClient;

    public InventoryClient() {
        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:8083")
                .build();
    }

    public void initializeStock(UUID productId) {
        restClient.post()
                .uri("/inventory/{productId}", productId)
                .retrieve()
                .toBodilessEntity();
    }
}
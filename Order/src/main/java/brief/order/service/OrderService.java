package brief.order.service;

import brief.order.client.ProductClient;
import brief.order.client.InventoryClient;
import brief.order.entity.Order;
import brief.order.repository.OrderRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    private final OrderRepository repository;
    private final ProductClient productClient;
    private final InventoryClient inventoryClient;

    public OrderService(
            OrderRepository repository,
            ProductClient productClient,
            InventoryClient inventoryClient) {

        this.repository = repository;
        this.productClient = productClient;
        this.inventoryClient = inventoryClient;
    }

    public List<Order> getAllOrders() {
        return repository.findAll();
    }

    public Order getOrderById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Commande introuvable"
                ));
    }

    public Order createOrder(Order order) {

        if (order.getProductId() == null ||
                order.getQuantity() == null ||
                order.getQuantity() <= 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Produit et quantité positive obligatoires"
            );
        }

        // Vérifier que le produit existe
        productClient.verifyProductExists(order.getProductId());

        // Décrémenter le stock
        inventoryClient.decreaseStock(
                order.getProductId(),
                order.getQuantity()
        );

        // Enregistrer uniquement une commande acceptée
        order.setId(null);
        order.setStatus("CREATED");

        return repository.save(order);
    }

    public Order updateStatus(UUID id, String status) {
        Order order = getOrderById(id);
        order.setStatus(status);
        return repository.save(order);
    }

    public void deleteOrder(UUID id) {
        Order order = getOrderById(id);
        repository.delete(order);
    }
}
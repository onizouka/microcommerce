package brief.inventory.service;

import brief.inventory.entity.Inventory;
import brief.inventory.repository.InventoryRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
public class InventoryService {

    private final InventoryRepository repository;

    public InventoryService(InventoryRepository repository) {
        this.repository = repository;
    }

    // Initialiser le stock à 0
    @Transactional
    public Inventory initializeStock(UUID productId) {

        if (repository.existsById(productId)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Stock déjà initialisé"
            );
        }

        return repository.save(new Inventory(productId, 0));
    }

    // Consulter le stock
    public Inventory getStock(UUID productId) {

        return repository.findById(productId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Inventaire introuvable"
                ));
    }

    // Modifier le stock
    @Transactional
    public Inventory updateStock(UUID productId, int quantity) {

        if (quantity < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La quantité ne peut pas être négative"
            );
        }

        Inventory inventory = repository
                .findByProductIdForUpdate(productId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Inventaire introuvable"
                ));

        inventory.setQuantity(quantity);

        return repository.save(inventory);
    }

    // Décrémenter le stock
    @Transactional
    public Inventory decreaseStock(UUID productId, int quantity) {

        if (quantity <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Quantité invalide"
            );
        }

        Inventory inventory = repository
                .findByProductIdForUpdate(productId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Inventaire introuvable"
                ));

        if (inventory.getQuantity() < quantity) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Stock insuffisant"
            );
        }

        inventory.setQuantity(
                inventory.getQuantity() - quantity
        );

        return repository.save(inventory);
    }
}
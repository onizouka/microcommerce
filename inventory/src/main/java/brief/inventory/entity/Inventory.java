package brief.inventory.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
public class Inventory {

    @Id
    private UUID productId;

    @Column(nullable = false)
    private Integer quantity = 0;

    public Inventory() {}

    public Inventory(UUID productId, Integer quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }

    public UUID getProductId() {
        return productId;
    }

    public void setProductId(UUID productId) {
        this.productId = productId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
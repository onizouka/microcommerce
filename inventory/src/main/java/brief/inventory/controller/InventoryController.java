package brief.inventory.controller;

import brief.inventory.entity.Inventory;
import brief.inventory.service.InventoryService;

import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) {
        this.service = service;
    }

    @PostMapping("/{productId}")
    public Inventory initializeStock(@PathVariable UUID productId) {
        return service.initializeStock(productId);
    }

    @GetMapping("/{productId}")
    public Inventory getStock(@PathVariable UUID productId) {
        return service.getStock(productId);
    }

    @PutMapping("/{productId}")
    public Inventory updateStock(
            @PathVariable UUID productId,
            @RequestBody Map<String, Integer> body) {

        return service.updateStock(
                productId,
                body.get("quantity")
        );
    }

    @PostMapping("/{productId}/decrease")
    public Inventory decreaseStock(
            @PathVariable UUID productId,
            @RequestBody Map<String, Integer> body) {

        return service.decreaseStock(
                productId,
                body.get("quantity")
        );
    }
}
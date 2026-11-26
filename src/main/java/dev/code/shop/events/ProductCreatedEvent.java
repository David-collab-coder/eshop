package dev.code.shop.events;

import java.time.LocalDateTime;
import java.util.UUID;

public class ProductCreatedEvent {

    private UUID uuid;

    private LocalDateTime createdAt;

    public ProductCreatedEvent() {
    }

    public ProductCreatedEvent(UUID uuid, LocalDateTime createdAt) {
        this.uuid = uuid;
        this.createdAt = createdAt;
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}

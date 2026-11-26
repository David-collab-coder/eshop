package dev.code.shop.events;

import java.time.LocalDateTime;
import java.util.UUID;

public class ProductRemovedEvent {

    private UUID uuid;
    private LocalDateTime removalTime;

    public ProductRemovedEvent() {
    }

    public ProductRemovedEvent(UUID uuid,LocalDateTime removalTime) {
        this.removalTime = removalTime;
        this.uuid = uuid;
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public LocalDateTime getRemovalTime() {
        return removalTime;
    }

    public void setRemovalTime(LocalDateTime removalTime) {
        this.removalTime = removalTime;
    }


}

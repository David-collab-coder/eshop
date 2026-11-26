package dev.code.shop.events;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class ProductEventsLog {
    private static final Logger log = LoggerFactory.getLogger(ProductEventsLog.class);


    @Async
    @EventListener
    public void createProductLog(ProductCreatedEvent event){
        log.info("product id {} created at {}",event.getUuid(),event.getCreatedAt());
    }

    @Async
    @EventListener
    public void removeProductLog(ProductRemovedEvent event){
        log.info("product id {} removed at {}",event.getUuid(),event.getRemovalTime());
    }
}

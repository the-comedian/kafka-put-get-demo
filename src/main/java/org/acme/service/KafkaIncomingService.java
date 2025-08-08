package org.acme.service;

import io.smallrye.reactive.messaging.kafka.KafkaRecord;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.acme.pojo.SimplePojo;
import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.jboss.logging.Logger;

import java.util.concurrent.CompletionStage;

@ApplicationScoped
public class KafkaIncomingService {

    @Inject
    Logger logger;

    @Incoming("test-in")
    public CompletionStage<Void> incoming(KafkaRecord<String, SimplePojo> record) {
        record.getHeaders().forEach(i -> {
            if ("test-header".equals(i.key()) && "test".equals(new String(i.value()))) {
                logger.info("got message");
            } else {
                logger.warn("unknown header");
            }
        });
        return record.ack();
    }

}

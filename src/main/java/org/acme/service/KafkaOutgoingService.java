package org.acme.service;

import io.smallrye.reactive.messaging.kafka.api.OutgoingKafkaRecordMetadata;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.acme.pojo.SimplePojo;
import org.apache.kafka.common.header.internals.RecordHeader;
import org.apache.kafka.common.header.internals.RecordHeaders;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.eclipse.microprofile.reactive.messaging.Message;

@ApplicationScoped
public class KafkaOutgoingService {

    @Inject
    @Channel("test-out")
    Emitter<SimplePojo> kafkaEmitter;

    public void send(SimplePojo pojo, String header) {
        Message<SimplePojo> message = Message.of(pojo)
                .addMetadata(
                        OutgoingKafkaRecordMetadata.builder()
                                .withHeaders(
                                        new RecordHeaders().add("test-header", header.getBytes())
                                )
                                .build()
                );
        kafkaEmitter.send(message);
    }

}

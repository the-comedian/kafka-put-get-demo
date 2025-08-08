package org.acme.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.acme.pojo.SimplePojo;
import org.acme.service.KafkaOutgoingService;

@Path("/hello")
public class AppResource {

    @Inject
    KafkaOutgoingService kafkaOutgoingService;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        return "Hello from Quarkus REST";
    }

    @POST
    @Path("/putInKafka")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.TEXT_PLAIN)
    public String putInKafka(SimplePojo simplePojo) {
        kafkaOutgoingService.send(simplePojo, simplePojo.getHeaderName());
        return "ok";
    }

}

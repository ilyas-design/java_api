package com.bibliotheque;

import com.bibliotheque.filter.RequestLoggingFilter;
import com.bibliotheque.resource.LivreResource;
import org.glassfish.jersey.jackson.JacksonFeature;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.server.ServerProperties;

// Jersey app setup: REST resource, request logging, JSON, validation errors in responses.
public class BibliothequeApplication extends ResourceConfig {

    public BibliothequeApplication() {
        register(RequestLoggingFilter.class);
        register(LivreResource.class);
        register(JacksonFeature.class);
        property(ServerProperties.BV_SEND_ERROR_IN_RESPONSE, true);
    }
}

package com.bibliotheque;

import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;

import java.net.URI;
import java.util.logging.Level;
import java.util.logging.Logger;

// Entry point: starts Grizzly HTTP server for the REST API.
public class Main {

    private static final String BASE_URI = "http://localhost:8080/api/";

    public static void main(String[] args) {
        try {
            ResourceConfig config = new BibliothequeApplication();
            HttpServer server = GrizzlyHttpServerFactory.createHttpServer(
                    URI.create(BASE_URI),
                    config,
                    true
            );

            System.out.println("Library API ready at " + BASE_URI);

            System.in.read();
            server.shutdown();
        } catch (Exception e) {
            Logger.getLogger(Main.class.getName()).log(Level.SEVERE, null, e);
        }
    }
}

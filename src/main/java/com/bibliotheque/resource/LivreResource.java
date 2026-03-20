package com.bibliotheque.resource;

import com.bibliotheque.model.Livre;
import com.bibliotheque.service.LivreService;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.net.URI;
import java.util.List;

// REST API endpoints for books (CRUD).
@Path("/livres")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class LivreResource {

    private final LivreService livreService = LivreService.getInstance();

    @GET
    public Response getLivres(@QueryParam("auteur") String auteur) {
        List<Livre> livres = auteur != null && !auteur.isBlank()
                ? livreService.findByAuteur(auteur)
                : livreService.findAll();
        return Response.ok(livres).build();
    }

    @GET
    @Path("/{id}")
    public Response getLivreById(@PathParam("id") Long id) {
        Livre livre = livreService.findById(id);
        if (livre == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(livre).build();
    }

    @POST
    public Response createLivre(@Valid Livre livre, @Context UriInfo uriInfo) {
        Livre created = livreService.create(livre);
        URI location = uriInfo.getAbsolutePathBuilder().path(created.getId().toString()).build();
        return Response.created(location).entity(created).build();
    }

    @PUT
    @Path("/{id}")
    public Response updateLivre(@PathParam("id") Long id, @Valid Livre livre) {
        Livre existing = livreService.findById(id);
        if (existing == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        Livre updated = livreService.update(id, livre);
        return Response.ok(updated).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteLivre(@PathParam("id") Long id) {
        if (livreService.findById(id) == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        livreService.delete(id);
        return Response.noContent().build();
    }
}

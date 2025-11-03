package recursos;

import entidades.Fabricante;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/fabricantes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class FabricanteRecurso {

  @GET
  public List<Fabricante> listar() {
    return Fabricante.listAll();
  }

  @GET
  @Path("/{id}")
  public Fabricante buscar(@PathParam("id") Long id) {
    return Fabricante.findById(id);
  }

  @POST
  @Transactional
  public Fabricante criar(Fabricante fabricante) {
    fabricante.persist();
    return fabricante;
  }

  @PUT
  @Path("/{id}")
  @Transactional
  public Fabricante atualizar(@PathParam("id") Long id, Fabricante fabricante) {
    Fabricante entity = Fabricante.findById(id);
    if (entity != null) {
      entity.nome = fabricante.nome;
    }
    return entity;
  }

  @DELETE
  @Path("/{id}")
  @Transactional
  public void deletar(@PathParam("id") Long id) {
    Fabricante.deleteById(id);
  }
}

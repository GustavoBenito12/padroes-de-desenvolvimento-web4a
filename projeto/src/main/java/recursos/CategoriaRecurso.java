package recursos;

import entidades.Categoria;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/categorias")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CategoriaRecurso {

  @GET
  public List<Categoria> listar() {
    return Categoria.listAll();
  }

  @GET
  @Path("/{id}")
  public Categoria buscar(@PathParam("id") Long id) {
    return Categoria.findById(id);
  }

  @POST
  @Transactional
  public Categoria criar(Categoria categoria) {
    categoria.persist();
    return categoria;
  }

  @PUT
  @Path("/{id}")
  @Transactional
  public Categoria atualizar(@PathParam("id") Long id, Categoria categoria) {
    Categoria entity = Categoria.findById(id);
    if (entity != null) {
      entity.nome = categoria.nome;
    }
    return entity;
  }

  @DELETE
  @Path("/{id}")
  @Transactional
  public void deletar(@PathParam("id") Long id) {
    Categoria.deleteById(id);
  }
}

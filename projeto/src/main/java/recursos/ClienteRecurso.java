package recursos;

import entidades.Cliente;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/clientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ClienteRecurso {

  @GET
  public List<Cliente> listar() {
    return Cliente.listAll();
  }

  @GET
  @Path("/{id}")
  public Cliente buscar(@PathParam("id") Long id) {
    return Cliente.findById(id);
  }

  @POST
  @Transactional
  public Cliente criar(Cliente cliente) {
    cliente.persist();
    return cliente;
  }

  @PUT
  @Path("/{id}")
  @Transactional
  public Cliente atualizar(@PathParam("id") Long id, Cliente cliente) {
    Cliente entity = Cliente.findById(id);
    if (entity != null) {
      entity.nome = cliente.nome;
      entity.cpf = cliente.cpf;
    }
    return entity;
  }

  @DELETE
  @Path("/{id}")
  @Transactional
  public void deletar(@PathParam("id") Long id) {
    Cliente.deleteById(id);
  }
}

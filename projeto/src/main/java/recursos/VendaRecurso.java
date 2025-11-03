package recursos;

import entidades.Venda;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/vendas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class VendaRecurso {

  @GET
  public List<Venda> listar() {
    return Venda.listAll();
  }

  @GET
  @Path("/{id}")
  public Venda buscar(@PathParam("id") Long id) {
    return Venda.findById(id);
  }

  @POST
  @Transactional
  public Venda criar(Venda venda) {
    venda.persist();
    return venda;
  }

  @PUT
  @Path("/{id}")
  @Transactional
  public Venda atualizar(@PathParam("id") Long id, Venda venda) {
    Venda entity = Venda.findById(id);
    if (entity != null) {
      entity.horario = venda.horario;
      entity.valorTotal = venda.valorTotal;
      entity.quantidadeTotal = venda.quantidadeTotal;
      entity.cliente = venda.cliente;
      entity.funcionario = venda.funcionario;
    }
    return entity;
  }

  @DELETE
  @Path("/{id}")
  @Transactional
  public void deletar(@PathParam("id") Long id) {
    Venda.deleteById(id);
  }
}

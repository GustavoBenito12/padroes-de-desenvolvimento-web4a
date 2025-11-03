package recursos;

import entidades.ItemVenda;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/itens-venda")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ItemVendaRecurso {

  @GET
  public List<ItemVenda> listar() {
    return ItemVenda.listAll();
  }

  @GET
  @Path("/{id}")
  public ItemVenda buscar(@PathParam("id") Long id) {
    return ItemVenda.findById(id);
  }

  @POST
  @Transactional
  public ItemVenda criar(ItemVenda itemVenda) {
    itemVenda.persist();
    return itemVenda;
  }

  @PUT
  @Path("/{id}")
  @Transactional
  public ItemVenda atualizar(@PathParam("id") Long id, ItemVenda itemVenda) {
    ItemVenda entity = ItemVenda.findById(id);
    if (entity != null) {
      entity.valorParcial = itemVenda.valorParcial;
      entity.quantidadeParcial = itemVenda.quantidadeParcial;
      entity.produto = itemVenda.produto;
      entity.venda = itemVenda.venda;
    }
    return entity;
  }

  @DELETE
  @Path("/{id}")
  @Transactional
  public void deletar(@PathParam("id") Long id) {
    ItemVenda.deleteById(id);
  }
}

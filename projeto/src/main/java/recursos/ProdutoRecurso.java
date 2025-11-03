package recursos;

import entidades.Produto;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/produtos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProdutoRecurso {

  @GET
  public List<Produto> listar() {
    return Produto.listAll();
  }

  @GET
  @Path("/{id}")
  public Produto buscar(@PathParam("id") Long id) {
    return Produto.findById(id);
  }

  @POST
  @Transactional
  public Produto criar(Produto produto) {
    produto.persist();
    return produto;
  }

  @PUT
  @Path("/{id}")
  @Transactional
  public Produto atualizar(@PathParam("id") Long id, Produto produto) {
    Produto entity = Produto.findById(id);
    if (entity != null) {
      entity.nome = produto.nome;
      entity.preco = produto.preco;
      entity.quantidade = produto.quantidade;
      entity.validade = produto.validade;
      entity.categoria = produto.categoria;
      entity.fabricante = produto.fabricante;
    }
    return entity;
  }

  @DELETE
  @Path("/{id}")
  @Transactional
  public void deletar(@PathParam("id") Long id) {
    Produto.deleteById(id);
  }
}

package recursos;

import entidades.Funcionario;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/funcionarios")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class FuncionarioRecurso {

  @GET
  public List<Funcionario> listar() {
    return Funcionario.listAll();
  }

  @GET
  @Path("/{id}")
  public Funcionario buscar(@PathParam("id") Long id) {
    return Funcionario.findById(id);
  }

  @POST
  @Transactional
  public Funcionario criar(Funcionario funcionario) {
    funcionario.persist();
    return funcionario;
  }

  @PUT
  @Path("/{id}")
  @Transactional
  public Funcionario atualizar(@PathParam("id") Long id, Funcionario funcionario) {
    Funcionario entity = Funcionario.findById(id);
    if (entity != null) {
      entity.nome = funcionario.nome;
      entity.cpf = funcionario.cpf;
    }
    return entity;
  }

  @DELETE
  @Path("/{id}")
  @Transactional
  public void deletar(@PathParam("id") Long id) {
    Funcionario.deleteById(id);
  }
}

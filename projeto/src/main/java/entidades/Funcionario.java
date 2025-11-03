package entidades;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "funcionario")
public class Funcionario extends PanacheEntityBase {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  public Long codigo;

  @Column(nullable = false, length = 150)
  public String nome;

  @Column(nullable = false, unique = true, length = 11)
  public String cpf;

  @OneToMany(mappedBy = "funcionario")
  public List<Venda> vendas;
}

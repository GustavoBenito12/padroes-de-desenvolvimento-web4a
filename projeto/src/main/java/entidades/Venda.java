package entidades;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "venda")
public class Venda extends PanacheEntityBase {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  public Long codigo;

  @Column(nullable = false)
  public LocalDateTime horario;

  @Column(nullable = false, precision = 10, scale = 2)
  public BigDecimal valorTotal;

  @Column(nullable = false)
  public Integer quantidadeTotal;

  @ManyToOne
  @JoinColumn(name = "cliente_codigo", nullable = false)
  public Cliente cliente;

  @ManyToOne
  @JoinColumn(name = "funcionario_codigo", nullable = false)
  public Funcionario funcionario;

  @OneToMany(mappedBy = "venda")
  public List<ItemVenda> itens;
}

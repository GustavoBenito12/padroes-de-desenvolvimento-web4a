package entidades;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "item_venda")
public class ItemVenda extends PanacheEntityBase {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  public Long codigo;

  @Column(nullable = false, precision = 10, scale = 2)
  public BigDecimal valorParcial;

  @Column(nullable = false)
  public Integer quantidadeParcial;

  @ManyToOne
  @JoinColumn(name = "produto_codigo", nullable = false)
  public Produto produto;

  @ManyToOne
  @JoinColumn(name = "venda_codigo", nullable = false)
  public Venda venda;
}

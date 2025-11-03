package entidades;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "produto")
public class Produto extends PanacheEntityBase {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  public Long codigo;

  @Column(nullable = false, length = 150)
  public String nome;

  @Column(nullable = false, precision = 10, scale = 2)
  public BigDecimal preco;

  @Column(nullable = false)
  public Integer quantidade;

  @Column(nullable = false)
  public LocalDate validade;

  @ManyToOne
  @JoinColumn(name = "categoria_codigo", nullable = false)
  public Categoria categoria;

  @ManyToOne
  @JoinColumn(name = "fabricante_codigo", nullable = false)
  public Fabricante fabricante;

  @OneToMany(mappedBy = "produto")
  public List<ItemVenda> itensVenda;
}

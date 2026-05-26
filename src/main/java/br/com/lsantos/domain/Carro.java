package br.com.lsantos.domain;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "tb_carro")
@NamedQuery(name="Carro.buscarTodos",
query="SELECT c FROM Carro c JOIN FETCH c.marca")
public class Carro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String modelo;
    private Integer ano;

    @ManyToOne(
            fetch = FetchType.LAZY,
            cascade = CascadeType.PERSIST
    )
    @JoinColumn(name = "id_marca")
    private Marca marca;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "tb_carro_acessorio",
            joinColumns = @JoinColumn(name = "id_carro"),
            inverseJoinColumns = @JoinColumn(name = "id_acessorio")
    )
    private List<Acessorio> acessorios;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "id_documento")
    private Documento documento;

    public Carro() {}

    public Carro(String modelo, Integer ano, Marca marca) {
        this.modelo = modelo;
        this.ano = ano;
        this.marca = marca;
    }

    public Long getId() { return id; }

    public void setAcessorios(List<Acessorio> acessorios) {
        this.acessorios = acessorios;
    }

    public void setDocumento(Documento documento) {
        this.documento = documento;
    }
}

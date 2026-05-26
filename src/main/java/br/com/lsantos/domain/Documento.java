package br.com.lsantos.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_documento")
public class Documento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String placa;
    private String renavam;

    @OneToOne(mappedBy = "documento")
    private Carro carro;

    public Documento() {}

    public Documento(String placa, String renavam) {
        this.placa = placa;
        this.renavam = renavam;
    }

    public Long getId() { return id; }
    public String getPlaca() { return placa; }
    public String getRenavam() { return renavam; }
}

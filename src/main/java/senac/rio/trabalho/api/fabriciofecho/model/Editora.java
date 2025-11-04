package senac.rio.trabalho.api.fabriciofecho.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "editoras")
public class Editora {


    public Editora() {
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public Character getNome() {
        return nome;
    }

    public void setNome(Character nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public Character getTelefone() {
        return telefone;
    }

    public void setTelefone(Character telefone) {
        this.telefone = telefone;
    }

    public List<Edicao> getEdicoes() {
        return edicoes;
    }

    public void setEdicoes(List<Edicao> edicoes) {
        this.edicoes = edicoes;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo")
    private Integer codigo;

    @Column(name = "nome")
    private Character nome;

    @Column(name = "endereco")
    private String endereco;

    @Column(name = "telefone")
    private Character telefone;


    @OneToMany(mappedBy = "editora")
    @JsonIgnore
    private List<Edicao> edicoes;


}

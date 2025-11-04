package senac.rio.trabalho.api.fabriciofecho.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
import java.util.Set;

@Data
@Entity
@Table(name = "livros")
public class Livro {

    public Livro() {
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public Character getTitulo() {
        return titulo;
    }

    public void setTitulo(Character titulo) {
        this.titulo = titulo;
    }

    public Short getAno() {
        return ano;
    }

    public void setAno(Short ano) {
        this.ano = ano;
    }

    public Lingua getLingua() {
        return lingua;
    }

    public void setLingua(Lingua lingua) {
        this.lingua = lingua;
    }

    public List<Edicao> getEdicoes() {
        return edicoes;
    }

    public void setEdicoes(List<Edicao> edicoes) {
        this.edicoes = edicoes;
    }

    public Set<Autor> getAutores() {
        return autores;
    }

    public void setAutores(Set<Autor> autores) {
        this.autores = autores;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo")
    private Integer codigo;

    @Column(name = "titulo")
    private Character titulo;

    @Column(name = "ano")
    private Short ano;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lingua_codigo")
    private Lingua lingua;

    @OneToMany(mappedBy = "livro")
    @JsonIgnore
    private List<Edicao> edicoes;

    @ManyToMany
    @JoinTable(
            name = "autores_livros",
            joinColumns = @JoinColumn(name = "livro_codigo"),
            inverseJoinColumns = @JoinColumn(name = "autor_codigo")
    )
    private Set<Autor> autores;
}

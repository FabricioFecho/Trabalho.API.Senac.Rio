package senac.rio.trabalho.api.fabriciofecho.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import senac.rio.trabalho.api.fabriciofecho.model.Editora;
import org.springframework.stereotype.Repository;


@Repository
public interface EditoraRepository extends JpaRepository<Editora, Integer> {
}

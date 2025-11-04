package senac.rio.trabalho.api.fabriciofecho.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import senac.rio.trabalho.api.fabriciofecho.model.Lingua;
import org.springframework.stereotype.Repository;

@Repository
public interface LinguaRepository extends JpaRepository<Lingua, Integer> {
}

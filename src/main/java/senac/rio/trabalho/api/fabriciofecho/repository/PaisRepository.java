package senac.rio.trabalho.api.fabriciofecho.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import senac.rio.trabalho.api.fabriciofecho.model.Pais;

@Repository
public interface PaisRepository extends JpaRepository<Pais, Integer> {
}

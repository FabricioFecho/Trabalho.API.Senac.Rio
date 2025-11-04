package senac.rio.trabalho.api.fabriciofecho.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import senac.rio.trabalho.api.fabriciofecho.exception.RecursoNaoEncontrado;
import senac.rio.trabalho.api.fabriciofecho.model.Pais;
import senac.rio.trabalho.api.fabriciofecho.repository.PaisRepository;

import java.util.List;

@Service
public class PaisService {


    @Autowired
    private PaisRepository paisRepository;

    public List<Pais> listarTodos() {
        return paisRepository.findAll();
    }

    public Pais buscarPorCodigo(Integer codigo) {
        return paisRepository.findById(codigo).orElseThrow(() -> new RecursoNaoEncontrado("Pais não encontrado!"));
    }

    public Pais salvar(Pais pais){
        return paisRepository.save(pais);
    }


    public Pais atualizar(Integer codigo, Pais paisDetalhes) {
        Pais pais = buscarPorCodigo(codigo);
        pais.setDescricao(paisDetalhes.getDescricao());
        return paisRepository.save(pais);
    }


    public void delete(Integer codigo) {
        Pais pais = buscarPorCodigo(codigo);
        paisRepository.delete(pais);
    }

}

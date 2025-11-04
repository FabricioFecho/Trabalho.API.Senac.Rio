package senac.rio.trabalho.api.fabriciofecho.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import senac.rio.trabalho.api.fabriciofecho.exception.RecursoNaoEncontrado;
import senac.rio.trabalho.api.fabriciofecho.model.Editora;
import senac.rio.trabalho.api.fabriciofecho.repository.EditoraRepository;

import java.util.List;

@Service
public class EditoraService {

    @Autowired
    private EditoraRepository editoraRepository;

    public List<Editora> listarTodas() {
        return editoraRepository.findAll();
    }

    public Editora buscarPorCodigo(Integer codigo) {
        return editoraRepository.findById(codigo).orElseThrow(() -> new RecursoNaoEncontrado("Editora não encontrada!"));
    }

    public Editora salvar(Editora editora) {
        return editoraRepository.save(editora);
    }

    public Editora atualizar(Integer codigo, Editora editoraDetalhes) {
        Editora editora = buscarPorCodigo(codigo);
        editora.setNome(editoraDetalhes.getNome());
        editora.setEdicoes(editoraDetalhes.getEdicoes());
        editora.setEndereco(editoraDetalhes.getEndereco());
        editora.setTelefone(editoraDetalhes.getTelefone());
        return editoraRepository.save(editora);
    }

    public void deletar(Integer codigo) {
        editoraRepository.deleteById(codigo);
    }

}

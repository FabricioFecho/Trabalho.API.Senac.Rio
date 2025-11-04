package senac.rio.trabalho.api.fabriciofecho.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import senac.rio.trabalho.api.fabriciofecho.model.Editora;
import senac.rio.trabalho.api.fabriciofecho.service.EditoraService;

import java.util.List;

@RestController
@RequestMapping("/api/editoras")
public class EditoraController {
    @Autowired
    private EditoraService editoraService;

    // --- READ ALL (Requisito 3: Retorna HTTP 200 OK) ---
    @GetMapping
    public ResponseEntity<List<Editora>> listarEditoras() {
        List<Editora> editoras = editoraService.listarTodas();
        return ResponseEntity.ok(editoras);
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<Editora> buscarAutorPorCodigo(@PathVariable Integer codigo) {
        Editora editora = editoraService.buscarPorCodigo(codigo);
        return ResponseEntity.ok(editora);
    }

    @PostMapping
    public ResponseEntity<Editora> addEditora(@RequestBody Editora editora) {
        Editora novoPais = editoraService.salvar(editora);
        return new ResponseEntity<>(novoPais, HttpStatus.CREATED);
    }

    @PutMapping("/codigo}")
    public ResponseEntity<Editora> atualizarEditora(@PathVariable Integer codigo, @RequestBody Editora editoraDetalhes) {
        Editora editoraAtt = editoraService.atualizar(codigo, editoraDetalhes);
        return ResponseEntity.ok(editoraAtt);
    }


    @DeleteMapping("/{codigo}")
    public ResponseEntity<Void> deletarEditora(@PathVariable Integer codigo) {
        editoraService.deletar(codigo);
        return ResponseEntity.noContent().build();
    }
}

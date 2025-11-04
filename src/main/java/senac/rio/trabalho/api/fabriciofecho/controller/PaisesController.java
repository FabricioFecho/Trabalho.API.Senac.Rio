package senac.rio.trabalho.api.fabriciofecho.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import senac.rio.trabalho.api.fabriciofecho.model.Pais;
import senac.rio.trabalho.api.fabriciofecho.service.PaisService;

import java.util.List;

@RestController
@RequestMapping("/api/paises")
public class PaisesController {

    @Autowired
    private PaisService paisService;

    // --- READ ALL (Requisito 3: Retorna HTTP 200 OK) ---
    @GetMapping
    public ResponseEntity<List<Pais>> listarPaises() {
        List<Pais> paises = paisService.listarTodos();
        return ResponseEntity.ok(paises);
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<Pais> buscarPaisPorId(@PathVariable Integer codigo) {
        Pais pais = paisService.buscarPorCodigo(codigo);
        return ResponseEntity.ok(pais);
    }

    @PostMapping
    public ResponseEntity<Pais> addPais(@RequestBody Pais pais) {
        Pais novoPais = paisService.salvar(pais);
        return new ResponseEntity<>(novoPais, HttpStatus.CREATED);
    }

    @PutMapping("/codigo}")
    public ResponseEntity<Pais> atualizarPais(@PathVariable Integer codigo, @RequestBody Pais paisDetalhes) {
        Pais paisAtualizado = paisService.atualizar(codigo, paisDetalhes);
        return ResponseEntity.ok(paisAtualizado);
    }


    @DeleteMapping("/{codigo}")
    public ResponseEntity<Void> deletarPais(@PathVariable Integer codigo) {
        paisService.delete(codigo);
        return ResponseEntity.noContent().build();
    }
}

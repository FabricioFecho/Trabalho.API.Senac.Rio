package senac.rio.trabalho.api.fabriciofecho.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import senac.rio.trabalho.api.fabriciofecho.model.Autor;
import senac.rio.trabalho.api.fabriciofecho.service.AutorService;

import java.util.List;

@RestController
@RequestMapping("/api/autores")
public class AutorController {
    @Autowired
    private AutorService autorService;

    // --- READ ALL (Requisito 3: Retorna HTTP 200 OK) ---
    @GetMapping
    public ResponseEntity<List<Autor>> listarAutores() {
        List<Autor> autores = autorService.listarTodos();
        return ResponseEntity.ok(autores);
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<Autor> buscarAutorPorCodigo(@PathVariable Integer codigo) {
        Autor autor = autorService.buscarPorCodigo(codigo);
        return ResponseEntity.ok(autor);
    }

    @PostMapping
    public ResponseEntity<Autor> addAutor(@RequestBody Autor pais) {
        Autor novoPais = autorService.salvar(pais);
        return new ResponseEntity<>(novoPais, HttpStatus.CREATED);
    }

    @PutMapping("/codigo}")
    public ResponseEntity<Autor> atualizarAutor(@PathVariable Integer codigo, @RequestBody Autor autorDetalhes) {
        Autor autorAtt = autorService.atualizar(codigo, autorDetalhes);
        return ResponseEntity.ok(autorAtt);
    }


    @DeleteMapping("/{codigo}")
    public ResponseEntity<Void> deletarPais(@PathVariable Integer codigo) {
        autorService.delete(codigo);
        return ResponseEntity.noContent().build();
    }
}

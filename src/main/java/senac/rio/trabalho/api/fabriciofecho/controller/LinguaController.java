package senac.rio.trabalho.api.fabriciofecho.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import senac.rio.trabalho.api.fabriciofecho.model.Lingua;
import senac.rio.trabalho.api.fabriciofecho.service.LinguaService;

import java.util.List;

@RestController
@RequestMapping("/api/linguas")
public class LinguaController {

    @Autowired
    private LinguaService linguaService;

    @GetMapping
    public ResponseEntity<List<Lingua>> listarTodas() {
        List<Lingua> linguas = linguaService.listarTodas();
        return ResponseEntity.ok(linguas);
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<Lingua> buscarPorCodigo(@PathVariable Integer codigo){
        Lingua lingua = linguaService.buscarPorCodigo(codigo);
        return ResponseEntity.ok(lingua);
    }

    @PostMapping
    public ResponseEntity<Lingua> addLingua(@RequestBody Lingua lingua){
        Lingua addLingua = linguaService.salvar(lingua);
        return ResponseEntity.ok(addLingua);
    }

    @PutMapping("/{codigo}")
    public ResponseEntity<Lingua>  editLingua(@PathVariable Integer codigo, @RequestBody Lingua lingua){
        Lingua attLingua = linguaService.atualizar(codigo, lingua);
        return ResponseEntity.ok(attLingua);
    }

    @DeleteMapping("/{codigo}")
    public ResponseEntity<Lingua> deleteLingua(@PathVariable Integer codigo){
        linguaService.delete(codigo);
        return ResponseEntity.noContent().build();
    }



}

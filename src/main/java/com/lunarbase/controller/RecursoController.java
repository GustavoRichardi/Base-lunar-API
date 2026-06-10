package com.lunarbase.controller;

import com.lunarbase.model.Recurso;
import com.lunarbase.model.TipoRecurso;
import com.lunarbase.service.RecursoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Endpoint consumido pelo aplicativo mobile.
 * Com o context-path /api/v1, o endereco final fica: /api/v1/recursos
 */
@RestController
@RequestMapping("/recursos")
@CrossOrigin(origins = "*", maxAge = 3600)
public class RecursoController {

    private final RecursoService recursoService;

    public RecursoController(RecursoService recursoService) {
        this.recursoService = recursoService;
    }

    @GetMapping
    public ResponseEntity<List<Recurso>> listar() {
        return ResponseEntity.ok(recursoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Recurso> buscarPorId(@PathVariable String id) {
        return ResponseEntity.ok(recursoService.buscarPorId(id));
    }

    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<Recurso>> listarPorTipo(@PathVariable TipoRecurso tipo) {
        return ResponseEntity.ok(recursoService.listarPorTipo(tipo));
    }

    @PostMapping
    public ResponseEntity<Recurso> cadastrar(@RequestBody Recurso recurso) {
        return ResponseEntity.status(HttpStatus.CREATED).body(recursoService.cadastrar(recurso));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Recurso> atualizar(@PathVariable String id, @RequestBody Recurso recurso) {
        return ResponseEntity.ok(recursoService.atualizar(id, recurso));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable String id) {
        recursoService.remover(id);
        return ResponseEntity.noContent().build();
    }
}

package com.example.modoforaneo;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/comidas")
public class ComidaController {

    private final ComidaRepository repositorio;

    public ComidaController(ComidaRepository repositorio) {
        this.repositorio = repositorio;
    }

    @GetMapping
    public List<Comida> obtenerTodas() {
        return repositorio.findAll();
    }

    @PostMapping
    public Comida guardarComida(@RequestBody Comida nuevaComida) {
        return repositorio.save(nuevaComida);
    }
}

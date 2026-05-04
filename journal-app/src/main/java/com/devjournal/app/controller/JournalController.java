package com.devjournal.app.controller;

import com.devjournal.app.model.Entrada;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/entradas")
public class JournalController {
    private List<Entrada> bitacora = new ArrayList<>();

    @GetMapping
    public List<Entrada> listarTodo() {
        return bitacora;
    }

    @PostMapping
    public String guardar(@RequestBody Entrada nuevaEntrada) {
        bitacora.add(nuevaEntrada);
        return "¡Entrada guardada con éxito!";
    }
}
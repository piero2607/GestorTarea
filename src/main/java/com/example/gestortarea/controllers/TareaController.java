package com.example.gestortarea.controllers;

import com.example.gestortarea.models.TareaModel;
import com.example.gestortarea.services.TareaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class TareaController {
    private final TareaService tareaService;

    public TareaController(TareaService tareaService) {
        this.tareaService = tareaService;
    }

    @PostMapping("/tarea")
    public ResponseEntity<TareaModel> crearTarea(@RequestBody TareaModel tarea){
        TareaModel creada=tareaService.crearTarea(tarea);
        return ResponseEntity.ok(creada);
    }

    @GetMapping("/tareas")
    public List<TareaModel> listarTareas(){
        return tareaService.listarTareas();
    }

    @DeleteMapping("/tarea/{id}")
    public ResponseEntity<Void> eliminarTarea(@PathVariable String id){
        tareaService.eliminarTarea(id);
        return ResponseEntity.noContent().build();
    }
}

package com.example.gestortarea.services;

import com.example.gestortarea.models.TareaModel;
import com.example.gestortarea.repositories.TareaRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TareaService {
    private final TareaRepository tareaRepository;

    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }
    public TareaModel crearTarea(TareaModel tarea){
        tarea.setEstado("pendiente");
        tarea.setFechaCreacion(LocalDateTime.now());
        tareaRepository.save(tarea);

        procesarTareaAsync(tarea);
        return tarea;
    }
    public List<TareaModel> listarTareas(){
        return tareaRepository.findAll();
    }
    public Optional<TareaModel> obtenerPorId(String id){
        return tareaRepository.findById(id);
    }
    public void eliminarTarea(String id){
        tareaRepository.deleteById(id);
    }

    @Async
    public void procesarTareaAsync(TareaModel tarea){
        try {
            Thread.sleep(5000);
            tarea.setEstado("Completda");
            tarea.setFechaFinalizacion(LocalDateTime.now());
            tareaRepository.save(tarea);
            System.out.printf("Tarea " +tarea.getTitulo()+ " Completada");
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }

}

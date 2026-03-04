package com.example.gestortarea.repositories;

import com.example.gestortarea.models.TareaModel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TareaRepository extends MongoRepository<TareaModel,String> {
}

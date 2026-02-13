package org.example.repository;

import org.example.model.Personaxe;
import org.example.model.Serie;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SerieRepository extends MongoRepository<Serie,Long> {
}

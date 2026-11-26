package com.estevan.br.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.estevan.br.entities.Animal;

public interface AnimalRepository extends JpaRepository<Animal, Long>{

}

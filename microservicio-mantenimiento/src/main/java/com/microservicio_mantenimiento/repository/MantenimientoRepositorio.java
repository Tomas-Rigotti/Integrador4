package com.microservicio_mantenimiento.repository;


import com.microservicio_mantenimiento.entity.Mantenimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;


public interface MantenimientoRepositorio extends MongoRepository<Mantenimiento, String> {

    @Query("{ \"id_monopatin\": ?0, \"fin\": null }")
    Optional<Mantenimiento> findByIdMonopatin(Long idMonopatin);

}

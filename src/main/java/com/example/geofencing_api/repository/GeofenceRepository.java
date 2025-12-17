package com.example.geofencing_api.repository;

import com.example.geofencing_api.model.Geofence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface GeofenceRepository extends JpaRepository<Geofence, Long> {

    // QUERY NATIVA: Usa a função ST_Contains do PostGIS para verificar se o ponto
    // fornecido (lat/lon) está dentro de qualquer geofence.
    // É o coração da detecção.
    @Query(value = "SELECT * FROM geofence " +
            "WHERE ST_Contains(geometria, ST_SetSRID(ST_MakePoint(:lon, :lat), 4326))",
            nativeQuery = true)
    Geofence findViolatedGeofence(@Param("lat") double latitude, @Param("lon") double longitude);
}

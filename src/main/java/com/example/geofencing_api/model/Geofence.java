package com.example.geofencing_api.model;

import com.example.geofencing_api.config.jackson.JtsGeometryGeoJsonDeserializer;
import jakarta.persistence.*;
import org.locationtech.jts.geom.Geometry;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

@Entity
public class Geofence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    // Mapeamento do tipo GEOMETRY do PostGIS
    // É recomendado usar GeometryCollection, Polygon, ou Circle (simulado)
    @Column(columnDefinition = "geometry")
    @JsonDeserialize(using = JtsGeometryGeoJsonDeserializer.class)
    private Geometry geometria;

    private String acaoGatilho; // Ex: ALERTA_SMS, LOG_GEOFENCE

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Geometry getGeometria() {
        return geometria;
    }

    public void setGeometria(Geometry geometria) {
        this.geometria = geometria;
    }

    public String getAcaoGatilho() {
        return acaoGatilho;
    }

    public void setAcaoGatilho(String acaoGatilho) {
        this.acaoGatilho = acaoGatilho;
    }
}
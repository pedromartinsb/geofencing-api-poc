package com.example.geofencing_api.config.jackson;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.io.geojson.GeoJsonReader;
import java.io.IOException;

/**
 * Deserializador customizado para converter uma string GeoJSON (JSON de entrada)
 * em um objeto JTS Geometry.
 */
public class JtsGeometryGeoJsonDeserializer extends JsonDeserializer<Geometry> {

    // O leitor JTS é thread-safe e pode ser uma instância única.
    private final GeoJsonReader reader = new GeoJsonReader();

    @Override
    public Geometry deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
        try {
            // 1. Lê todo o JSON GeoJSON como um nó (estrutura de árvore)
            JsonNode geoJsonNode = p.getCodec().readTree(p);

            // 2. Converte o nó JSON de volta para uma string para o GeoJsonReader
            String geoJsonString = geoJsonNode.toString();

            // 3. Usa o GeoJsonReader do JTS para converter a string em Geometry
            return reader.read(geoJsonString);

        } catch (org.locationtech.jts.io.ParseException e) {
            // Se o formato GeoJSON estiver inválido
            throw new IOException("Falha ao parsear GeoJSON para JTS Geometry. Verifique o formato.", e);
        }
    }
}

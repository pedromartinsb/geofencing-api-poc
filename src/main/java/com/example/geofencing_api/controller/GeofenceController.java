package com.example.geofencing_api.controller;

import com.example.geofencing_api.dtos.LocationCheckRequest;
import com.example.geofencing_api.model.Geofence;
import com.example.geofencing_api.service.GeofenceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/geofences")
public class GeofenceController {

    @Autowired
    private GeofenceService geofenceService;

    @PostMapping
    public Geofence createGeofence(@RequestBody Geofence geofence) {
        // Assume que a geometria (GeoJSON) já está sendo convertida/mapeada corretamente.
        return geofenceService.save(geofence);
    }

    @GetMapping
    public List<Geofence> getAllGeofences() {
        return geofenceService.findAll();
    }

    @PostMapping("/check-location")
    public Geofence checkLocation(@RequestBody LocationCheckRequest request) {
        return geofenceService.checkAndLog(request.latitude(), request.longitude());
    }
}

package com.example.geofencing_api.service;

import com.example.geofencing_api.model.Geofence;
import com.example.geofencing_api.repository.GeofenceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GeofenceService {

    @Autowired
    private GeofenceRepository geofenceRepository;

    // Objeto Spring que permite enviar mensagens para destinos WebSocket
    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    // Variável de estado para simular o controle de ENTRY/EXIT (POC simplificada)
    private Long lastViolatedGeofenceId = null;

    public Geofence save(Geofence geofence) {
        return geofenceRepository.save(geofence);
    }

    public List<Geofence> findAll() {
        return geofenceRepository.findAll();
    }

    public Geofence checkAndLog(double lat, double lon) {
        Geofence violated = geofenceRepository.findViolatedGeofence(lat, lon);

        if (violated != null) {
            if (lastViolatedGeofenceId == null || !lastViolatedGeofenceId.equals(violated.getId())) {
                String logMessage = String.format("ENTRY: Ponto (%.4f, %.4f) ENTROU na geocerca '%s' (ID: %d)",
                        lat, lon, violated.getNome(), violated.getId());
                // Envia a mensagem pelo WebSocket para o tópico /topic/geofence-logs
                messagingTemplate.convertAndSend("/topic/geofence-logs", logMessage);
                lastViolatedGeofenceId = violated.getId();
            }
            return violated;

        } else if (lastViolatedGeofenceId != null) {
            // O ponto estava em uma cerca e saiu
            String logMessage = String.format("EXIT: Ponto (%.4f, %.4f) SAIU da geocerca anterior (ID: %d)",
                    lat, lon, lastViolatedGeofenceId);
            messagingTemplate.convertAndSend("/topic/geofence-logs", logMessage);
            lastViolatedGeofenceId = null;
        }

        return null;
    }
}

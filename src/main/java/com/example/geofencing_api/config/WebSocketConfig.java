package com.example.geofencing_api.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.*;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        // Habilita um broker simples de memória para enviar mensagens para o cliente
        config.enableSimpleBroker("/topic");
        // Prefixo para mensagens que o cliente envia para o servidor (não usado nesta POC)
        config.setApplicationDestinationPrefixes("/app");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // Endpoint que o frontend usará para estabelecer a conexão WebSocket (Ex: ws://localhost:8080/ws)
        registry.addEndpoint("/ws").setAllowedOriginPatterns("*").withSockJS();
    }
}

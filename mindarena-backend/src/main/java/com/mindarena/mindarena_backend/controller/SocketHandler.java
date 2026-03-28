package com.mindarena.mindarena_backend.controller;


import com.corundumstudio.socketio.SocketIOClient;
import com.corundumstudio.socketio.SocketIOServer;
import com.corundumstudio.socketio.annotation.OnConnect;
import com.corundumstudio.socketio.annotation.OnDisconnect;
import com.corundumstudio.socketio.annotation.OnEvent;
import com.mindarena.mindarena_backend.dto.request.IntrospectRequest;
import com.mindarena.mindarena_backend.entity.WebSocketSession;
import com.mindarena.mindarena_backend.service.AuthenticationService;
import com.mindarena.mindarena_backend.service.UserService;
import com.mindarena.mindarena_backend.service.WebSocketSessionService;
import com.nimbusds.jose.JOSEException;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
@Component
public class SocketHandler {
    private final AuthenticationService authenticationService;
    private final WebSocketSessionService webSocketSessionService;
//    private final CallLogService callLogService;
    private final UserService userService;
    private final ModelMapper modelMapper;



}

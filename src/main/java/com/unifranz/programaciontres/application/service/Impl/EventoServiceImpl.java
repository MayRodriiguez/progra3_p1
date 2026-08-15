package com.unifranz.programaciontres.application.service.Impl;

import com.unifranz.programaciontres.application.service.EventoService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class EventoServiceImpl implements EventoService {

    @Override
    public Map<String, Object> validarAcceso (int dolares, boolean bolivianos){
    
    double dolares = entrada.get("dolares");
    double tasaCambio = 7;
    double bolivianos = dolares * bolivianos;

    System.out.println("monto: " + dolares + " dolares " + bolivianos + " bolivianos");

    respuesta.put("dolares", dolares);


    return respuesta;
}

}

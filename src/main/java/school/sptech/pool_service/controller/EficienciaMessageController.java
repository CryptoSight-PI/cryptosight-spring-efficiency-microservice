package school.sptech.pool_service.controller;

import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import school.sptech.pool_service.entity.EficienciaMessage;

import java.time.LocalDateTime;

@Controller
public class EficienciaMessageController {

    @MessageMapping("/channel.send/{clientId}")
    @SendTo("/topic/channel/{clientId")
    public EficienciaMessage sendToClient(@DestinationVariable Long clientId, EficienciaMessage eficienciaMessage) {
        eficienciaMessage.setTimestamp(LocalDateTime.now());
        return eficienciaMessage;
    }
}

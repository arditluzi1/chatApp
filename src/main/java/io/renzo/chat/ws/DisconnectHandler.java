package io.renzo.chat.ws;

import io.renzo.chat.dto.Msg;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

@Slf4j
@Component
@RequiredArgsConstructor
public class DisconnectHandler {

    private final SimpMessagingTemplate tpl;

    @EventListener
    public void onDisconnect(SessionDisconnectEvent e) {
        StompHeaderAccessor ha = StompHeaderAccessor.wrap(e.getMessage());
        String user = (String) ha.getSessionAttributes().get("user");
        if (user == null) return;
        
        log.info("{} left", user);
        Msg m = new Msg();
        m.setType(Msg.Type.LEAVE);
        m.setSender(user);
        tpl.convertAndSend("/topic/room", m);
    }
}

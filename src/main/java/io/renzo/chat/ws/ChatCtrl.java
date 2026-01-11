package io.renzo.chat.ws;

import io.renzo.chat.dto.Msg;
import org.springframework.messaging.handler.annotation.*;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.stereotype.Controller;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Controller
public class ChatCtrl {

    @MessageMapping("/send")
    @SendTo("/topic/room")
    public Msg send(@Payload Msg m) {
        m.setTime(LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm")));
        return m;
    }

    @MessageMapping("/join")
    @SendTo("/topic/room")
    public Msg join(@Payload Msg m, SimpMessageHeaderAccessor ha) {
        ha.getSessionAttributes().put("user", m.getSender());
        m.setTime(LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm")));
        return m;
    }

    @MessageMapping("/typing")
    @SendTo("/topic/room")
    public Msg typing(@Payload Msg m) {
        return m;
    }
}

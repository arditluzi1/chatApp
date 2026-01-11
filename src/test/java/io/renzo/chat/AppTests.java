package io.renzo.chat;

import io.renzo.chat.dto.Msg;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AppTests {

    @Test
    void contextLoads() {}

    @Test
    void msgDto() {
        Msg m = new Msg();
        m.setSender("bob");
        m.setContent("hey");
        m.setType(Msg.Type.CHAT);
        
        assertEquals("bob", m.getSender());
        assertEquals("hey", m.getContent());
    }
}

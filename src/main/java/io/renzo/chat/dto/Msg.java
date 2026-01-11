package io.renzo.chat.dto;

import lombok.Data;

@Data
public class Msg {
    public enum Type { CHAT, JOIN, LEAVE, TYPING }
    
    private Type type;
    private String content;
    private String sender;
    private String time;
}

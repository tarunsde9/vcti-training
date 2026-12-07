package Mediator;

import java.util.ArrayList;

import java.util.List;

public class ChatUser implements User {
    private ChatRoom chatRoom;
    private String name;

    public ChatUser(ChatRoom chatRoom, String name) {
        this.chatRoom = chatRoom;
        this.name = name;
    }

    @Override
    public void sendMessage(String msg) {
        System.out.println(name + " sends: " + msg);
        chatRoom.broadcastMessage(msg, this);
    }

    @Override
    public void receiveMessage(String msg) {
        System.out.println(name + " receives: " + msg);
    }
}

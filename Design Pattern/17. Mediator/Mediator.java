package Mediator;

import java.util.ArrayList;

import java.util.List;

public interface Mediator {
    void broadcastMessage(String message, User sender);
}

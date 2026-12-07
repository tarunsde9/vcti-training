package Flyweight;

import java.util.HashMap;

import java.util.Map;

public class Symbol implements CharacterInterface {
    private char symbol;

    public Symbol(char symbol) {
        this.symbol = symbol;
    }

    @Override
    public void render() {
        System.out.println("Rendered Symbol: " + symbol);
    }
}

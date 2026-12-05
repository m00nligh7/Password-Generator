package com.moonlight.passwordgenerator.enums;

public enum SymbolType {
    UPPERCASE("ABCDEFGHIJKLMNOPQRSTUVWXYZ"),
    LOWERCASE("abcdefghijklmnopqrstuvwxyz"),
    DIGITS("1234567890"),
    SPECIAL_SYMBOLS("!@#$%&*-_?+=.");

    private final String symbols;
    SymbolType (String symbols) {
        this.symbols = symbols;
    }
    public String getSymbols() {
        return symbols;
    }
}

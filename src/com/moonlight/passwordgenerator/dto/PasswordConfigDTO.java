package com.moonlight.passwordgenerator.dto;

public class PasswordConfigDTO {
    private int length;

    private boolean includeUppercase;
    
    private boolean includeLowercase;

    private boolean includeSpecialSymbols;

    private boolean includeDigits;

    //length - getter & setter
    public int getLength() {
        return length;
    }

    public void setLength(int passwordLength) {
        this.length = passwordLength;
    }

    //includeUppercase - getter & setter
    public boolean getIncludeUppercase() {
        return includeUppercase;
    }

    public void setIncludeUppercase(boolean option) {
        this.includeUppercase = option;
    }

    //includeLowercase - getter & setter
    public boolean getIncludeLowercase() {
        return includeLowercase;
    }

    public void setIncludeLowercase(boolean option) {
        this.includeLowercase = option;
    }

    //includeSpecialSymbols - getter & setter
    public boolean getIncludeSpecialSymbols() {
        return includeSpecialSymbols;
    }

    public void setIncludeSpecialSymbols(boolean option) {
        this.includeSpecialSymbols = option;
    }

    //includeDigits - getter & setter
    public boolean getIncludeDigits() {
        return includeDigits;
    }

    public void setIncludeDigits(boolean option) {
        this.includeDigits = option;
    }
}

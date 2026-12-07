package com.moonlight.passwordgenerator.service;

import java.util.Random;

import com.moonlight.passwordgenerator.dto.PasswordConfigDTO;
import com.moonlight.passwordgenerator.enums.SymbolType;

public class PasswordGenerator {
    public static String generatePassword(PasswordConfigDTO passwordConfigDTO) {
        Random random = new Random();

        StringBuilder symbols = new StringBuilder();

        StringBuilder generatedPassword = new StringBuilder();

        checkOptions(symbols, passwordConfigDTO);
        if (symbols.length() != 0) {
            for(int i = 1; i <= passwordConfigDTO.getLength(); i++) {
                int randomNumber = 0;
                randomNumber = random.nextInt(symbols.length());
                generatedPassword.append(symbols.charAt(randomNumber));
            }
        } 
        else {
            throw new IllegalArgumentException("You can't generate a password without any symbols.");
        }
        return generatedPassword.toString();
    }
    
    private static void checkOptions(StringBuilder symbols, PasswordConfigDTO passwordConfigDTO) {
        // checking, what user chose
        if (passwordConfigDTO.getIncludeUppercase()) {
            symbols.append(SymbolType.UPPERCASE.getSymbols());
        }

        if(passwordConfigDTO.getIncludeLowercase()) {
            symbols.append(SymbolType.LOWERCASE.getSymbols());
        }

        if (passwordConfigDTO.getIncludeSpecialSymbols()) {
            symbols.append(SymbolType.SPECIAL_SYMBOLS.getSymbols());
        }

        if(passwordConfigDTO.getIncludeDigits()) {
            symbols.append(SymbolType.DIGITS.getSymbols());
        }
    }
}

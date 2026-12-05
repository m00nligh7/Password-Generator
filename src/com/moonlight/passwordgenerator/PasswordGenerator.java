package com.moonlight.passwordgenerator;

import java.util.Random;
import java.util.Scanner;

import com.moonlight.passwordgenerator.enums.SymbolType;

public class PasswordGenerator {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String uppercaseAlphabet = SymbolType.UPPERCASE.getSymbols();
        String lowercaseAlphabet = SymbolType.LOWERCASE.getSymbols();
        String digits = SymbolType.DIGITS.getSymbols();
        String specialSymbols = SymbolType.SPECIAL_SYMBOLS.getSymbols();

        StringBuilder symbols = new StringBuilder("");

        byte symbolCount = 0;
        byte randomNumber = 0;
        byte choice = 0;
        String generatedPassword = "";
        
        try{
            System.out.print("How many characters will the be in the password? ");
            symbolCount = scanner.nextByte();
            if(symbolCount <= 0){
                System.out.println("Error: You can't generate a password that is less than 0 characters.");
                System.exit(0);
            }
        }
        catch(Exception ex){
            // Capturing the moment, if user enters number which is greater than 127 due to the byte type of variable
            System.out.println("Error: You can't generate a password that is more than 127 characters.");
            // Lol, why you need a password which is greater than 127 characters 💀 127 is enough
        }

        try{
            System.out.println("What letter case option do you want in your password?");
            System.out.println("1. Big ");
            System.out.println("2. Small ");
            System.out.println("3. Both");
            System.out.print("Your choice (Type it like 1 or 3): ");
            choice = scanner.nextByte();
            if(choice == 1){
                symbols.append(uppercaseAlphabet);
            }
            else if(choice == 2){
                symbols.append(lowercaseAlphabet);
            }
            else if(choice == 3){
                symbols.append(uppercaseAlphabet);
                symbols.append(lowercaseAlphabet);
            }
            else{
                System.out.println("Error: You chose the wrong option.");
            }
        }
        catch(Exception ex){
            System.out.println("Error: You wrote non-existent options.");
        }

        try{
            System.out.println("Do you want symbols/numbers in your password?");
            System.out.println("1. Special symbols ");
            System.out.println("2. Numbers ");
            System.out.println("3. Both");
            System.out.print("Your choice (Type it like 1 or 3): ");
            choice = scanner.nextByte();
            if(choice == 1){
                symbols.append(specialSymbols);
            }
            else if(choice == 2){
                symbols.append(digits);
            }
            else if(choice == 3){
                symbols.append(specialSymbols);
                symbols.append(digits);
            }
            else{
                System.out.println("Error: You chose the wrong option.");
            }
        }
        catch(Exception ex){
            System.out.println("Error: You wrote non-existent options.");
        }
        
        // Lets finally generate our amazing password :3
        for(byte i = 1; i <= symbolCount; i++){
            randomNumber = (byte)random.nextInt(symbols.length());
            generatedPassword += symbols.charAt(randomNumber);
            
        }
        System.out.println("Your password is: " + generatedPassword);
        scanner.close();
    }
}

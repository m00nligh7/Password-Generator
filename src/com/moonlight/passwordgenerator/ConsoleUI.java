package com.moonlight.passwordgenerator;

import java.util.Scanner;

import com.moonlight.passwordgenerator.service.PasswordGenerator;
import com.moonlight.passwordgenerator.dto.PasswordConfigDTO;

public class ConsoleUI {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        PasswordConfigDTO passwordConfigDTO = new PasswordConfigDTO();
        
        try {
            System.out.print("How many characters will the be in the password?: ");
            passwordConfigDTO.setLength(scanner.nextInt());
        } catch (Exception ex) {
            System.out.println("Error: You wrote non-existent option.");
        }
        
        passwordConfigDTO.setIncludeUppercase(askQuestion("Does your password include uppercase letters? (y / n): ", scanner));

        passwordConfigDTO.setIncludeLowercase(askQuestion("Does your password include lowercase letters? (y / n): ", scanner));

        passwordConfigDTO.setIncludeSpecialSymbols(askQuestion("Does your password include special symbols? (y / n): ", scanner));

        passwordConfigDTO.setIncludeDigits(askQuestion("Does your password include digits? (y / n): ", scanner));

        try {
            System.out.println("Your password is: " + PasswordGenerator.generatePassword(passwordConfigDTO));
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
        
        scanner.close();
    }

    private static boolean askQuestion(String question, Scanner scanner) {
        System.out.print(question);

        char choice = scanner.next()
                        .trim()
                        .toLowerCase()
                        .charAt(0);

        switch(choice) {
            case 'y':
                return true;
            case 'n':
                return false;
            default:
                System.out.println("Error: You wrote non-existent option.");
                break;
        }
        return false;
    }
}

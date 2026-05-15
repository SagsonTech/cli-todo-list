package com.mycompany.cli.todo.list;

import com.mycompany.cli.todo.list.enums.ScreenMessageEnum;
import com.mycompany.cli.todo.list.custom_exceptions.ScreenMessageException;

import java.util.List;
import java.util.Random;

public class Utils {
    public static void printMessage(String message, ScreenMessageEnum messageType) throws ScreenMessageException {
        String structuredMessage = message.trim();
        if (structuredMessage.isEmpty()) throw new ScreenMessageException("Message text was not provided.", true);
        
        switch(messageType) {
            case ScreenMessageEnum.TITLE:
                System.out.println("\n****************************************************");
                System.out.println(structuredMessage);
                System.out.println("****************************************************\n");
                break;
                
            case ScreenMessageEnum.INSTRUCTION:
                System.out.println("\n>>> " + structuredMessage);
                break;
                
            case ScreenMessageEnum.SUCCESS:
                System.out.println("\nSUCCESS: " + structuredMessage + "!");
                break;
                
            case ScreenMessageEnum.ERROR:
                System.out.println("\nERROR: " + structuredMessage + "!");
                break;
                
            case ScreenMessageEnum.USER_INPUT:
                System.out.print("INPUT: " + structuredMessage + ": ");
                break;
            default:
                break;
        }
    }
    
    public static void printOptionList(List<String> options) {
        System.out.println("\n****************************************************");
        
        for (int i = 0; i < options.size(); i++) {
            System.out.println(i + " - " + options.get(i));
        }
        
        System.out.println("\n****************************************************");
    }
    
    public static int generateRandomId(int minVal, int maxVal) {
        Random random = new Random();
        return random.nextInt(maxVal - minVal + 1) + minVal;
    }
}

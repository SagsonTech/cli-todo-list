package com.mycompany.cli.todo.list.enums;

public enum ScreenMessageEnum {
    TITLE("Title Message"),
    INSTRUCTION("Instruction Message"),
    ERROR("Error Message"),
    USER_INPUT("User Input"),
    SUCCESS("Success Message");
    
    private String screenMessageDescription;
    
    private ScreenMessageEnum(String screenMessageDescription) {
        this.screenMessageDescription = screenMessageDescription;
    }
    
    public String getScreenMessageDescription() {
        return this.screenMessageDescription;
    }
}

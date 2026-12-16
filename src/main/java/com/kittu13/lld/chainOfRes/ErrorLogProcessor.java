package com.kittu13.lld.chainOfRes;

public class ErrorLogProcessor extends LoggProcessor{
    public ErrorLogProcessor(LoggProcessor nextLogProcessor) {
        super(nextLogProcessor);
    }
    public void log(int level, String message){
        if(level == 3){
            System.out.println("Error logs: " + message);
        } else{
            super.log(level, message);
        }
    }
}

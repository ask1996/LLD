package com.kittu13.lld.chainOfRes;

public class DebugLogProcessor extends LoggProcessor{
    public DebugLogProcessor(LoggProcessor nextLogProcessor) {
        super(nextLogProcessor);
    }
    public void log(int level, String message){
        if(level == 1){
            System.out.println("Debug logs: " + message);
        } else{
            super.log(level, message);
        }
    }
}

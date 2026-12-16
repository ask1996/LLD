package com.kittu13.lld.chainOfRes;

public class InfoLogProcessor extends LoggProcessor{
    LoggProcessor nextLogProcessor;

    public InfoLogProcessor(LoggProcessor nextLogProcessor) {
        super(nextLogProcessor);
    }

    public void log(int level, String message){
        if(level == 2){
            System.out.println("INFO logs: " + message);
        } else{
            super.log(level, message);
        }
    }


}

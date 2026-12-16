package com.kittu13.lld.chainOfRes;

public abstract class LoggProcessor {
    LoggProcessor nextLogProcessor;

    LoggProcessor(LoggProcessor nextLogProcessor){
        this.nextLogProcessor = nextLogProcessor;
    }

    public void log(int level, String message){
        if(nextLogProcessor!=null){
            nextLogProcessor.log(level, message);
        }
    }
}

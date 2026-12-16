package com.kittu13.lld.composite;

import java.io.File;
import java.util.List;

public class FIleType implements FIleSystem {
    String fileName;
    FIleType( String fileName){
        this.fileName = fileName;
    }

    @Override
    public void ls() {
        System.out.println("fileName: " + fileName);
    }
}

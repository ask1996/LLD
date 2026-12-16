package com.kittu13.lld.composite;

import java.util.List;

public class Directory implements FIleSystem{

    List<FIleSystem> filesList;
    String fileName;
    Directory(List<FIleSystem> filesList,  String fileName){
        this.filesList = filesList;
        this.fileName = fileName;
    }

    @Override
    public void ls() {
        System.out.println("Directory: " + fileName);
        for(FIleSystem file: filesList){
            file.ls();
        }
    }
}

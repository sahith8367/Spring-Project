package com.example.demoProject02.game02;

import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DataCenter {
    DataRetrive dataRetrive;
    public DataCenter(DataRetrive dataRetrive){
        this.dataRetrive=dataRetrive;
    }
    public int findMax(){
        return Arrays.stream(dataRetrive.data()).max().orElse(0);
    }
}

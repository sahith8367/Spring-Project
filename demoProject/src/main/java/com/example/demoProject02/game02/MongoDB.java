package com.example.demoProject02.game02;

import org.springframework.stereotype.Component;

@Component
public class MongoDB implements DataRetrive{
    @Override
    public int[] data() {
        return new int[] {12 , 13 ,14 ,15 ,16 ,17};
    }
}

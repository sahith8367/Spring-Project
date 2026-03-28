package com.example.demoProject02.game02;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class MySQL implements DataRetrive{
    @Override
    public int[] data() {
        return new int[] { 10 , 20 ,30,40,90};
    }
}

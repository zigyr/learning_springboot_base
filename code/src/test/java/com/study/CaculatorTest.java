package com.study;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CaculatorTest {
    @Test
    public void add(){
        Caculator c = new Caculator();
        assertEquals(3, c.add(1, 2));
    }
}

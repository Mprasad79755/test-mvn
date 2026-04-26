package com.bytonix.example.sampleapp;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.testng.Assert;

/**
 * Unit test for simple App.
 */
public class AppTest {

    /**
     * Rigorous Test :-)
     */
    @Test
    public void shouldAnswerWithTrue() {
        assertTrue(true);
    }
    
    @Test
    public void Addtest() {
    	Assert.assertEquals(App.add(5, 5), 10);
    }
    
    @Test
    public void AddtestFail() {
    	Assert.assertEquals(App.add(5, 5), 10);
    }
}

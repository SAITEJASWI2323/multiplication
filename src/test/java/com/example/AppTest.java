package com.example;
import static org.junit.Assert.assertEquals;
import org.junit.Test;
public class AppTest {
    @Test
    public void testMultiply() {
        App obj = new App();
        assertEquals(15, obj.multiply(5, 3));
    }
}

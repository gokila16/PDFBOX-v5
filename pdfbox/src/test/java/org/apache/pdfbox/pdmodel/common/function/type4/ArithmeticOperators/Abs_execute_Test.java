package com.example.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AbsTest {

    @Test
    void testPositiveNumber() throws Exception {
        Abs calculator = new Abs();
        assertEquals(5, calculator.abs(5));
    }

    @Test
    void testNegativeNumber() throws Exception {
        Abs calculator = new Abs();
        assertEquals(10, calculator.abs(-10));
    }

    @Test
    void testZero() throws Exception {
        Abs calculator = new Abs();
        assertEquals(0, calculator.abs(0));
    }

    @Test
    void testStaticAbsMethod() throws Exception {
        assertEquals(15, Abs.staticAbs(-15));
    }

    @Test
    void testAbsTypeDeclaration() throws Exception {
        Abs myAbsObject;
        myAbsObject = new Abs();
        assertEquals(20, myAbsObject.abs(-20));
    }
}
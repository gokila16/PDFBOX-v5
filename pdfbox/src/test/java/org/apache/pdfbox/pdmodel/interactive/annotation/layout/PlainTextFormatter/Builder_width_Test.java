package com.example.test;

import com.example.builder.Builder;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class MyBuilderTest {

    @Test
    void testBuilderInstantiation() throws Exception {
        Builder builder = new Builder();
        assertNotNull(builder);
    }

    @Test
    void testBuilderStaticReference() throws Exception {
        assertNotNull(Builder.class);
    }

    @Test
    void testBuilderMethodCall() throws Exception {
        // Assuming Builder has a no-arg constructor and a build() method that returns an Object
        Object builtObject = new Builder().build();
        assertNotNull(builtObject);
    }
}
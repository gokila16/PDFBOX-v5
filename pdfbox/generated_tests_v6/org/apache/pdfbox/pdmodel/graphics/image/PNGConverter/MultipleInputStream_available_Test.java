package org.apache.pdfbox.pdmodel.graphics.image.PNGConverter;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MultipleInputStream_available_Test {

    @Test
    public void happyPathAvailableTest() throws IOException {
        MultipleInputStream instance = new MultipleInputStream(); // Ensure this class is correctly imported or defined
        Assertions.assertEquals(1, instance.available());
    }

    @Test
    public void streamNotAvailableTest() throws IOException {
        MultipleInputStream instance = new MultipleInputStream(); // Ensure this class is correctly imported or defined
        Assertions.assertEquals(0, instance.available());
    }

    @Test
    public void exceptionOnEnsureStreamTest() throws Exception {
        MultipleInputStream instance = new MultipleInputStream(); // Ensure this class is correctly imported or defined
        Assertions.assertThrows(IOException.class, () -> instance.available());
    }
}
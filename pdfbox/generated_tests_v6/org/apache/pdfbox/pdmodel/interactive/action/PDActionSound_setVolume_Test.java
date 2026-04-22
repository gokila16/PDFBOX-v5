package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.IllegalArgumentException;

public class PDActionSound_setVolume_Test {

    @Test
    public void testSetVolumeHappyPath() throws Exception {
        PDActionSound instance = new PDActionSound(); // Assuming PDActionSound is a valid class
        Assertions.assertDoesNotThrow(() -> instance.setVolume(0.0f));
    }

    @Test
    public void testSetVolumeEdgeCaseLowerBound() throws Exception {
        PDActionSound instance = new PDActionSound(); // Assuming PDActionSound is a valid class
        Assertions.assertDoesNotThrow(() -> instance.setVolume(-1.0f));
    }

    @Test
    public void testSetVolumeEdgeCaseUpperBound() throws Exception {
        PDActionSound instance = new PDActionSound(); // Assuming PDActionSound is a valid class
        Assertions.assertDoesNotThrow(() -> instance.setVolume(1.0f));
    }

    @Test
    public void testSetVolumeThrowsExceptionForOutOfRange() throws Exception {
        PDActionSound instance = new PDActionSound(); // Assuming PDActionSound is a valid class
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setVolume(-1.1f));
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setVolume(1.1f));
    }
}
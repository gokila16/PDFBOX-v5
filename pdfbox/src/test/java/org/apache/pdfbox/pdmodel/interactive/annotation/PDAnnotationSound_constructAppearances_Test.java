package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDSoundAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceDictionary;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceEntry;

import static org.junit.jupiter.api.Assertions.*;

public class PDAnnotationSound_constructAppearances_Test {

    @Test
    void constructAppearancesWithDefaultHandler() throws Exception {
        // Setup:
        PDAnnotationSound instance = new PDAnnotationSound();
        PDDocument document = new PDDocument();

        // Method calls:
        instance.constructAppearances(document);
        PDAppearanceDictionary appearanceDictionary = instance.getAppearance();
        PDAppearanceEntry appearanceEntry = appearanceDictionary.getNormalAppearance();
        COSDictionary cosObject = appearanceEntry.getCOSObject();

        // Assertions:
        assertNotNull(instance.getAppearance(), "Appearance dictionary should be created.");
        assertNotNull(instance.getAppearance().getNormalAppearance(), "Normal appearance entry should be created.");
        assertNotNull(instance.getAppearance().getNormalAppearance().getCOSObject(), "COSObject for normal appearance should be created.");
    }

    @Test
    void constructAppearancesWithCustomHandler() throws Exception {
        // Setup:
        PDAnnotationSound instance = new PDAnnotationSound();
        PDDocument document = new PDDocument();
        PDSoundAppearanceHandler handler = new PDSoundAppearanceHandler(instance, document);
        instance.setAppearanceHandler(handler);

        // Method calls:
        instance.constructAppearances(document);
        PDAppearanceDictionary appearanceDictionary = instance.getAppearance();
        PDAppearanceEntry appearanceEntry = appearanceDictionary.getNormalAppearance();
        COSDictionary cosObject = appearanceEntry.getCOSObject();

        // Assertions:
        assertNotNull(instance.getAppearance(), "Appearance dictionary should be created.");
        assertNotNull(instance.getAppearance().getNormalAppearance(), "Normal appearance entry should be created.");
        assertNotNull(instance.getAppearance().getNormalAppearance().getCOSObject(), "COSObject for normal appearance should be created.");
    }
}
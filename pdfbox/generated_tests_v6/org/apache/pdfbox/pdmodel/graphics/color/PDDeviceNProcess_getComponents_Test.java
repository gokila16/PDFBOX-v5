package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDDeviceNProcess_getComponents_Test {

    private class PDDeviceNProcess {
        private COSDictionary dictionary = new COSDictionary();

        public List<String> getComponents() {
            COSArray cosComponents = dictionary.getCOSArray(COSName.COMPONENTS);
            if (cosComponents == null) {
                return new ArrayList<>(0);
            }
            List<String> components = new ArrayList<>(cosComponents.toCOSNameStringList());
            return components;
        }

        public void setDictionary(COSDictionary dictionary) {
            this.dictionary = dictionary;
        }
    }

    @Test
    void happyPathGetComponents() throws Exception {
        COSArray cosComponents = new COSArray();
        cosComponents.add(new COSName("Cyan"));
        cosComponents.add(new COSName("Magenta"));
        cosComponents.add(new COSName("Yellow"));
        COSDictionary dictionary = new COSDictionary();
        dictionary.set(COSName.COMPONENTS, cosComponents);
        PDDeviceNProcess instance = new PDDeviceNProcess();
        instance.setDictionary(dictionary);
        List<String> components = instance.getComponents();
        Assertions.assertEquals(List.of("Cyan", "Magenta", "Yellow"), components);
    }

    @Test
    void emptyComponents() throws Exception {
        COSArray cosComponents = new COSArray();
        COSDictionary dictionary = new COSDictionary();
        dictionary.set(COSName.COMPONENTS, cosComponents);
        PDDeviceNProcess instance = new PDDeviceNProcess();
        instance.setDictionary(dictionary);
        List<String> components = instance.getComponents();
        Assertions.assertTrue(components.isEmpty());
    }

    @Test
    void nullComponents() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        PDDeviceNProcess instance = new PDDeviceNProcess();
        instance.setDictionary(dictionary);
        List<String> components = instance.getComponents();
        Assertions.assertTrue(components.isEmpty());
    }
}
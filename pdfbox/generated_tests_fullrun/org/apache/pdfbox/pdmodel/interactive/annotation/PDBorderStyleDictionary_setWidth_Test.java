package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.graphics.PDLineDashPattern;

class PDBorderStyleDictionary_setWidth_Test {

    @Test
    void setWidthWithIntegerLikeFloat() throws Exception {
        // Setup: PDBorderStyleDictionary instance = new PDBorderStyleDictionary();
        PDBorderStyleDictionary instance = new PDBorderStyleDictionary();

        // Method calls: instance.setWidth(2.0f);
        instance.setWidth(2.0f);

        // Assertions: assertEquals(2.0f, instance.getWidth(), 0.001f);
        Assertions.assertEquals(2.0f, instance.getWidth(), 0.001f);
    }

    @Test
    void setWidthWithNonIntegerFloat() throws Exception {
        // Setup: PDBorderStyleDictionary instance = new PDBorderStyleDictionary();
        PDBorderStyleDictionary instance = new PDBorderStyleDictionary();

        // Method calls: instance.setWidth(2.5f);
        instance.setWidth(2.5f);

        // Assertions: assertEquals(2.5f, instance.getWidth(), 0.001f);
        Assertions.assertEquals(2.5f, instance.getWidth(), 0.001f);
    }

    @Test
    void setWidthToZero() throws Exception {
        // Setup: PDBorderStyleDictionary instance = new PDBorderStyleDictionary();
        PDBorderStyleDictionary instance = new PDBorderStyleDictionary();

        // Method calls: instance.setWidth(0.0f);
        instance.setWidth(0.0f);

        // Assertions: assertEquals(0.0f, instance.getWidth(), 0.001f);
        Assertions.assertEquals(0.0f, instance.getWidth(), 0.001f);
    }
}
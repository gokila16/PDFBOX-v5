package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSInteger;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class PDStructureElement_getClassNames_Test {

    @Test
    void testGetClassNamesWithSingleCOSName() {
        // Arrange
        PDStructureElement element = new PDStructureElement(new COSDictionary());
        element.setCOSObject(createCOSObjectWithSingleName("ClassName1"));

        // Act
        Revisions<String> classNames = element.getClassNames();

        // Assert
        assertNotNull(classNames);
        assertEquals(1, classNames.size());
        assertEquals("ClassName1", classNames.getObject(0));
    }

    @Test
    void testGetClassNamesWithCOSArray() {
        // Arrange
        PDStructureElement element = new PDStructureElement(new COSDictionary());
        element.setCOSObject(createCOSObjectWithArray(new String[]{"ClassName1", "ClassName2"}, new long[]{1, 2}));

        // Act
        Revisions<String> classNames = element.getClassNames();

        // Assert
        assertNotNull(classNames);
        assertEquals(2, classNames.size());
        assertEquals("ClassName1", classNames.getObject(0));
        assertEquals("ClassName2", classNames.getObject(1));
        assertEquals(1, classNames.getRevisionNumber("ClassName1"));
        assertEquals(2, classNames.getRevisionNumber("ClassName2"));
    }

    private COSBase createCOSObjectWithSingleName(String name) {
        COSName cosName = COSName.getPDFName(name);
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.getPDFName("Class"), cosName); // Use getPDFName for CLASS
        return cosDictionary;
    }

    private COSBase createCOSObjectWithArray(String[] names, long[] revisions) {
        COSArray cosArray = new COSArray();
        for (String name : names) {
            cosArray.add(COSName.getPDFName(name));
        }
        for (long revision : revisions) {
            cosArray.add(new COSInteger(revision)); // Use default constructor
        }
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.getPDFName("Class"), cosArray); // Use getPDFName for CLASS
        return cosDictionary;
    }
}
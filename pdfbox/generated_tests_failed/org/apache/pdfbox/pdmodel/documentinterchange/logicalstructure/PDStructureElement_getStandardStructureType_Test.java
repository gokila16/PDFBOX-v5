package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import java.util.Map;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDStructureElement_getStandardStructureType_Test
{
    @Test
    void getStandardStructureType_noRoleMapEntry() throws Exception
    {
        // Setup:
        COSDictionary elementDictionary = new COSDictionary();
        elementDictionary.setItem(COSName.S, COSName.P);
        COSDictionary roleMapDictionary = new COSDictionary();
        elementDictionary.setItem(COSName.ROLE_MAP, roleMapDictionary);
        // The error "incompatible types: PDStructureNode cannot be converted to java.lang.String"
        // at column 61 (pointing to (PDStructureNode) null) indicates that the compiler
        // is attempting to use a constructor where the first argument is a String.
        // The structure type is "P" as set in elementDictionary.setItem(COSName.S, COSName.P).
        PDStructureElement element = new PDStructureElement("P", elementDictionary);

        // Method calls:
        String actualStandardStructureType = element.getStandardStructureType();

        // Assertions:
        Assertions.assertEquals("P", actualStandardStructureType);
    }

    @Test
    void getStandardStructureType_roleMapEntryIsString() throws Exception
    {
        // Setup:
        COSDictionary elementDictionary = new COSDictionary();
        elementDictionary.setItem(COSName.S, COSName.P);
        COSDictionary roleMapDictionary = new COSDictionary();
        roleMapDictionary.setString("P", "Paragraph");
        elementDictionary.setItem(COSName.ROLE_MAP, roleMapDictionary);
        // The error "incompatible types: PDStructureNode cannot be converted to java.lang.String"
        // at column 61 (pointing to (PDStructureNode) null) indicates that the compiler
        // is attempting to use a constructor where the first argument is a String.
        // The structure type is "P" as set in elementDictionary.setItem(COSName.S, COSName.P).
        PDStructureElement element = new PDStructureElement("P", elementDictionary);

        // Method calls:
        String actualStandardStructureType = element.getStandardStructureType();

        // Assertions:
        Assertions.assertEquals("Paragraph", actualStandardStructureType);
    }

    @Test
    void getStandardStructureType_roleMapEntryIsNotString() throws Exception
    {
        // Setup:
        COSDictionary elementDictionary = new COSDictionary();
        elementDictionary.setItem(COSName.S, COSName.P);
        COSDictionary roleMapDictionary = new COSDictionary();
        roleMapDictionary.setItem("P", COSInteger.get(123));
        elementDictionary.setItem(COSName.ROLE_MAP, roleMapDictionary);
        // The error "incompatible types: PDStructureNode cannot be converted to java.lang.String"
        // at column 61 (pointing to (PDStructureNode) null) indicates that the compiler
        // is attempting to use a constructor where the first argument is a String.
        // The structure type is "P" as set in elementDictionary.setItem(COSName.S, COSName.P).
        PDStructureElement element = new PDStructureElement("P", elementDictionary);

        // Method calls:
        String actualStandardStructureType = element.getStandardStructureType();

        // Assertions:
        Assertions.assertEquals("P", actualStandardStructureType);
    }
}
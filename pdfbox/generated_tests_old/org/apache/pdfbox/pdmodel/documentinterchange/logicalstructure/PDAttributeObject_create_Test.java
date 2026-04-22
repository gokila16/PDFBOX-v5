package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDAttributeObject_create_Test {

    @Test
    public void testCreateDefaultAttributeObject() {
        COSDictionary defaultAttributeDictionary = new COSDictionary();
        // No owner set, should return default
        PDAttributeObject attributeObject = PDAttributeObject.create(defaultAttributeDictionary);
        
        // Check that the created object is not null
        assertNotNull(attributeObject, "Expected a non-null PDAttributeObject when no owner is specified");
    }
}
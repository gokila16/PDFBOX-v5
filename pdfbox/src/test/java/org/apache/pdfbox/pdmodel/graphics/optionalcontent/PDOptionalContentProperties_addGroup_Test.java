package org.apache.pdfbox.pdmodel.oc;

import org.junit.jupiter.api.*;
import java.util.ArrayList;
import java.util.Collection;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.oc.PDOptionalContentGroup;
import org.apache.pdfbox.pdmodel.oc.PDOptionalContentProperties;

public class PDOptionalContentProperties_addGroup_Test {

    @Test
    public void addGroup_firstCallInitializesOrder() throws Exception {
        // Setup:
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        PDOptionalContentGroup ocg1 = new PDOptionalContentGroup("test1");

        // Method calls:
        instance.addGroup(ocg1);

        // Assertions:
        COSArray ocgsArray = instance.getOCGs();
        org.junit.jupiter.api.Assertions.assertNotNull(ocgsArray);
        org.junit.jupiter.api.Assertions.assertNotNull(ocgsArray.getObject(0));
        org.junit.jupiter.api.Assertions.assertTrue(ocgsArray.getObject(0) instanceof COSDictionary);
        COSDictionary ocgsCosDict1 = (COSDictionary) ocgsArray.getObject(0);
        org.junit.jupiter.api.Assertions.assertEquals(COSName.OCG, ocgsCosDict1.getName(COSName.TYPE));
        org.junit.jupiter.api.Assertions.assertEquals("test1", ocgsCosDict1.getName(COSName.NAME));
        org.junit.jupiter.api.Assertions.assertNull(ocgsArray.getObject(1)); // Verify only one element was added to OCGs

        COSDictionary dictionary = instance.getD();
        COSArray orderArray = dictionary.getCOSArray(COSName.ORDER);
        org.junit.jupiter.api.Assertions.assertNotNull(orderArray);
        org.junit.jupiter.api.Assertions.assertNotNull(orderArray.getObject(0));
        org.junit.jupiter.api.Assertions.assertTrue(orderArray.getObject(0) instanceof COSDictionary);
        COSDictionary orderCosDict1 = (COSDictionary) orderArray.getObject(0);
        org.junit.jupiter.api.Assertions.assertEquals(COSName.OCG, orderCosDict1.getName(COSName.TYPE));
        org.junit.jupiter.api.Assertions.assertEquals("test1", orderCosDict1.getName(COSName.NAME));
        org.junit.jupiter.api.Assertions.assertNull(orderArray.getObject(1)); // Verify only one element was added to Order

        // Verify that the same COSBase object is added to both OCGs and Order arrays
        org.junit.jupiter.api.Assertions.assertSame(ocgsArray.getObject(0), orderArray.getObject(0));
    }

    @Test
    public void addGroup_subsequentCallUsesExistingOrder() throws Exception {
        // Setup:
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        PDOptionalContentGroup ocg1 = new PDOptionalContentGroup("test1");
        PDOptionalContentGroup ocg2 = new PDOptionalContentGroup("test2");
        instance.addGroup(ocg1); // This call initializes the "Order" array
        COSDictionary dictionary = instance.getD();
        COSArray initialOrderArray = dictionary.getCOSArray(COSName.ORDER); // Capture the initial array reference

        // Method calls:
        instance.addGroup(ocg2);

        // Assertions for OCGs array:
        COSArray ocgsArray = instance.getOCGs();
        org.junit.jupiter.api.Assertions.assertNotNull(ocgsArray);

        // Assertions for ocg1 in OCGs
        org.junit.jupiter.api.Assertions.assertNotNull(ocgsArray.getObject(0));
        org.junit.jupiter.api.Assertions.assertTrue(ocgsArray.getObject(0) instanceof COSDictionary);
        COSDictionary ocgsCosDict1 = (COSDictionary) ocgsArray.getObject(0);
        org.junit.jupiter.api.Assertions.assertEquals(COSName.OCG, ocgsCosDict1.getName(COSName.TYPE));
        org.junit.jupiter.api.Assertions.assertEquals("test1", ocgsCosDict1.getName(COSName.NAME));

        // Assertions for ocg2 in OCGs
        org.junit.jupiter.api.Assertions.assertNotNull(ocgsArray.getObject(1));
        org.junit.jupiter.api.Assertions.assertTrue(ocgsArray.getObject(1) instanceof COSDictionary);
        COSDictionary ocgsCosDict2 = (COSDictionary) ocgsArray.getObject(1);
        org.junit.jupiter.api.Assertions.assertEquals(COSName.OCG, ocgsCosDict2.getName(COSName.TYPE));
        org.junit.jupiter.api.Assertions.assertEquals("test2", ocgsCosDict2.getName(COSName.NAME));
        org.junit.jupiter.api.Assertions.assertNull(ocgsArray.getObject(2)); // Verify two elements in OCGs

        // Assertions for Order array:
        COSArray currentOrderArray = dictionary.getCOSArray(COSName.ORDER);
        org.junit.jupiter.api.Assertions.assertNotNull(currentOrderArray);
        org.junit.jupiter.api.Assertions.assertSame(initialOrderArray, currentOrderArray); // Verify it's the same array instance

        // Assertions for ocg1 in Order
        org.junit.jupiter.api.Assertions.assertNotNull(currentOrderArray.getObject(0));
        org.junit.jupiter.api.Assertions.assertTrue(currentOrderArray.getObject(0) instanceof COSDictionary);
        COSDictionary orderCosDict1 = (COSDictionary) currentOrderArray.getObject(0);
        org.junit.jupiter.api.Assertions.assertEquals(COSName.OCG, orderCosDict1.getName(COSName.TYPE));
        org.junit.jupiter.api.Assertions.assertEquals("test1", orderCosDict1.getName(COSName.NAME));

        // Assertions for ocg2 in Order
        org.junit.jupiter.api.Assertions.assertNotNull(currentOrderArray.getObject(1));
        org.junit.jupiter.api.Assertions.assertTrue(currentOrderArray.getObject(1) instanceof COSDictionary);
        COSDictionary orderCosDict2 = (COSDictionary) currentOrderArray.getObject(1);
        org.junit.jupiter.api.Assertions.assertEquals(COSName.OCG, orderCosDict2.getName(COSName.TYPE));
        org.junit.jupiter.api.Assertions.assertEquals("test2", orderCosDict2.getName(COSName.NAME));
        org.junit.jupiter.api.Assertions.assertNull(currentOrderArray.getObject(2)); // Verify two elements in Order

        // Verify that the same COSBase objects are added to both OCGs and Order arrays
        org.junit.jupiter.api.Assertions.assertSame(ocgsArray.getObject(0), currentOrderArray.getObject(0));
        org.junit.jupiter.api.Assertions.assertSame(ocgsArray.getObject(1), currentOrderArray.getObject(1));
    }
}
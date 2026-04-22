package org.apache.pdfbox.pdmodel.interactive.action;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionEmbeddedGoTo;
import org.apache.pdfbox.pdmodel.interactive.action.OpenMode; // Added this import to resolve "cannot find symbol: class OpenMode"

public class PDActionEmbeddedGoTo_getOpenInNewWindow_Test {

    @Test
    void getOpenInNewWindow_newWindowWhenCOSBooleanTrue() throws Exception {
        // Setup:
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        COSDictionary dictionary = instance.getCOSObject();
        // Fix: COSDictionary uses setItem, not put. No explicit cast to COSBase is needed as COSBoolean extends COSBase.
        dictionary.setItem(COSName.NEW_WINDOW, COSBoolean.TRUE);

        // Method calls:
        // Fix: Changed PDActionEmbeddedGoTo.OpenMode to OpenMode after adding the import.
        OpenMode actualOpenMode = instance.getOpenInNewWindow();

        // Assertions:
        // Fix: Changed PDActionEmbeddedGoTo.OpenMode to OpenMode after adding the import.
        Assertions.assertEquals(OpenMode.NEW_WINDOW, actualOpenMode);
    }

    @Test
    void getOpenInNewWindow_sameWindowWhenCOSBooleanFalse() throws Exception {
        // Setup:
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        COSDictionary dictionary = instance.getCOSObject();
        // Fix: COSDictionary uses setItem, not put. No explicit cast to COSBase is needed as COSBoolean extends COSBase.
        dictionary.setItem(COSName.NEW_WINDOW, COSBoolean.FALSE);

        // Method calls:
        // Fix: Changed PDActionEmbeddedGoTo.OpenMode to OpenMode after adding the import.
        OpenMode actualOpenMode = instance.getOpenInNewWindow();

        // Assertions:
        // Fix: Changed PDActionEmbeddedGoTo.OpenMode to OpenMode after adding the import.
        Assertions.assertEquals(OpenMode.SAME_WINDOW, actualOpenMode);
    }

    @Test
    void getOpenInNewWindow_userPreferenceWhenEntryIsNull() throws Exception {
        // Setup:
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo(); // Dictionary will be empty by default, so NEW_WINDOW entry is null.

        // Method calls:
        // Fix: Changed PDActionEmbeddedGoTo.OpenMode to OpenMode after adding the import.
        OpenMode actualOpenMode = instance.getOpenInNewWindow();

        // Assertions:
        // Fix: Changed PDActionEmbeddedGoTo.OpenMode to OpenMode after adding the import.
        Assertions.assertEquals(OpenMode.USER_PREFERENCE, actualOpenMode);
    }

    @Test
    void getOpenInNewWindow_userPreferenceWhenEntryIsNotBoolean() throws Exception {
        // Setup:
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        COSDictionary dictionary = instance.getCOSObject();
        // Fix: COSDictionary uses setItem, not put. No explicit cast to COSBase is needed as COSInteger extends COSBase.
        dictionary.setItem(COSName.NEW_WINDOW, COSInteger.get(123));

        // Method calls:
        // Fix: Changed PDActionEmbeddedGoTo.OpenMode to OpenMode after adding the import.
        OpenMode actualOpenMode = instance.getOpenInNewWindow();

        // Assertions:
        // Fix: Changed PDActionEmbeddedGoTo.OpenMode to OpenMode after adding the import.
        Assertions.assertEquals(OpenMode.USER_PREFERENCE, actualOpenMode);
    }
}
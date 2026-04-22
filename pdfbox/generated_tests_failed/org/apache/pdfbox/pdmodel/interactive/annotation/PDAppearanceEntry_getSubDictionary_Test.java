package org.apache.pdfbox.pdmodel.interactive.annotation;

import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.common.COSDictionaryMap;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAppearanceEntry_getSubDictionary_Test {

    @Test
    public void getSubDictionaryThrowsIllegalStateExceptionWhenNotSubDictionary() throws Exception {
        // Scenario: The PDAppearanceEntry instance does not represent an appearance subdictionary, causing isSubDictionary() to return false.
        // Covers branches: Branch 1 (taken)
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        // Assume isSubDictionary() returns false for a dictionary without /Type /Appearance
        PDAppearanceEntry instance = new PDAppearanceEntry(cosDictionary);
        // Method calls:
        // instance.getSubDictionary()
        // Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> instance.getSubDictionary());
    }

    @Test
    public void getSubDictionaryReturnsEmptyMapWhenDictionaryIsEmpty() throws Exception {
        // Scenario: The PDAppearanceEntry instance represents an empty appearance subdictionary, causing isSubDictionary() to return true but the internal COSDictionary to be empty.
        // Covers branches: Branch 1 (not taken), Branch 2 (loop body does not execute)
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        // Assume adding /Type /Appearance makes isSubDictionary() return true
        COSName typeKey = new COSName("Type");
        COSName appearanceValue = new COSName("Appearance");
        cosDictionary.setItem(typeKey, appearanceValue);
        PDAppearanceEntry instance = new PDAppearanceEntry(cosDictionary);
        // Method calls:
        Map<COSName, PDAppearanceStream> result = instance.getSubDictionary();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof COSDictionaryMap);
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    public void getSubDictionaryReturnsMapWithAppearanceStreams() throws Exception {
        // Scenario: The PDAppearanceEntry instance represents an appearance subdictionary containing multiple COSStream entries.
        // Covers branches: Branch 1 (not taken), Branch 2 (loop body executes), Branch 3 (taken)
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        COSName typeKey = new COSName("Type");
        COSName appearanceValue = new COSName("Appearance");
        cosDictionary.setItem(typeKey, appearanceValue);

        COSName streamName1 = new COSName("N1");
        COSStream cosStream1 = new COSStream();
        cosDictionary.setItem(streamName1, cosStream1);

        COSName streamName2 = new COSName("N2");
        COSStream cosStream2 = new COSStream();
        cosDictionary.setItem(streamName2, cosStream2);

        PDAppearanceEntry instance = new PDAppearanceEntry(cosDictionary);

        Map<COSName, PDAppearanceStream> expectedMap = new HashMap<>();
        expectedMap.put(streamName1, new PDAppearanceStream(cosStream1));
        expectedMap.put(streamName2, new PDAppearanceStream(cosStream2));
        // Method calls:
        Map<COSName, PDAppearanceStream> result = instance.getSubDictionary();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof COSDictionaryMap);
        Assertions.assertEquals(2, result.size());
        Assertions.assertTrue(result.containsKey(streamName1));
        Assertions.assertTrue(result.containsKey(streamName2));
        Assertions.assertEquals(expectedMap.get(streamName1).getCOSObject(), result.get(streamName1).getCOSObject());
        Assertions.assertEquals(expectedMap.get(streamName2).getCOSObject(), result.get(streamName2).getCOSObject());
    }

    @Test
    public void getSubDictionarySkipsNonStreamEntries() throws Exception {
        // Scenario: The PDAppearanceEntry instance represents an appearance subdictionary containing a mix of COSStream and non-COSStream entries. Only COSStream entries should be included in the result.
        // Covers branches: Branch 1 (not taken), Branch 2 (loop body executes), Branch 3 (taken), Branch 3 (not taken)
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        COSName typeKey = new COSName("Type");
        COSName appearanceValue = new COSName("Appearance");
        cosDictionary.setItem(typeKey, appearanceValue);

        COSName streamName = new COSName("S1");
        COSStream cosStream = new COSStream();
        cosDictionary.setItem(streamName, cosStream);

        COSName nonStreamName1 = new COSName("NS1");
        COSName nonStreamValue1 = new COSName("Value1"); // Non-stream COSBase
        cosDictionary.setItem(nonStreamName1, nonStreamValue1);

        COSName nonStreamName2 = new COSName("NS2");
        COSDictionary nonStreamValue2 = new COSDictionary(); // Another non-stream COSBase
        cosDictionary.setItem(nonStreamName2, nonStreamValue2);

        PDAppearanceEntry instance = new PDAppearanceEntry(cosDictionary);

        Map<COSName, PDAppearanceStream> expectedMap = new HashMap<>();
        expectedMap.put(streamName, new PDAppearanceStream(cosStream));
        // Method calls:
        Map<COSName, PDAppearanceStream> result = instance.getSubDictionary();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof COSDictionaryMap);
        Assertions.assertEquals(1, result.size());
        Assertions.assertTrue(result.containsKey(streamName));
        Assertions.assertFalse(result.containsKey(nonStreamName1));
        Assertions.assertFalse(result.containsKey(nonStreamName2));
        Assertions.assertEquals(expectedMap.get(streamName).getCOSObject(), result.get(streamName).getCOSObject());
    }
}
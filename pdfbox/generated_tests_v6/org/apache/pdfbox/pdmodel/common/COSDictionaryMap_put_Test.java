package org.apache.pdfbox.pdmodel.common;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

class COSDictionaryMap_put_Test {

    @Test
    void happyPathPutTest() throws Exception {
        COSDictionaryMap instance = new COSDictionaryMap((Map) null, (COSDictionary) null);
        String key = "testKey";
        COSObjectable value = new COSObjectable() {
            @Override
            public COSBase getCOSObject() {
                return null; // Provide a valid implementation if needed
            }
        }; // Using an anonymous class to implement COSObjectable
        instance.put(key, value);
        Assertions.assertEquals(value, instance.get(key));
    }

    @Test
    void nullKeyPutTest() throws Exception {
        COSDictionaryMap instance = new COSDictionaryMap((Map) null, (COSDictionary) null);
        COSObjectable value = new COSObjectable() {
            @Override
            public COSBase getCOSObject() {
                return null; // Provide a valid implementation if needed
            }
        }; // Using an anonymous class to implement COSObjectable
        Executable executable = () -> instance.put(null, value);
        Assertions.assertThrows(NullPointerException.class, executable);
    }

    @Test
    void nullValuePutTest() throws Exception {
        COSDictionaryMap instance = new COSDictionaryMap((Map) null, (COSDictionary) null);
        String key = "testKey";
        Executable executable = () -> instance.put(key, null);
        Assertions.assertThrows(NullPointerException.class, executable);
    }
}
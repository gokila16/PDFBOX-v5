package org.apache.pdfbox.pdmodel.interactive.action;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;

public class TestPDActionEmbeddedGoTo {

    @Test
    void testConstructor() throws Exception {
        // Reference PDActionEmbeddedGoTo as a type and in a constructor call
        PDActionEmbeddedGoTo action = new PDActionEmbeddedGoTo();
        Assertions.assertNotNull(action);
        Assertions.assertEquals("GoToE", action.getType());

        COSDictionary dictionary = new COSDictionary();
        dictionary.setName("S", "GoToE");
        PDActionEmbeddedGoTo actionFromDict = new PDActionEmbeddedGoTo(dictionary);
        Assertions.assertNotNull(actionFromDict);
        Assertions.assertEquals("GoToE", actionFromDict.getType());
    }

    @Test
    void testGetType() throws Exception {
        PDActionEmbeddedGoTo action = new PDActionEmbeddedGoTo();
        Assertions.assertEquals("GoToE", action.getType());
    }
}
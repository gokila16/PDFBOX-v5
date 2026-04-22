package org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentProperties;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSName; // Importing COSName
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentProperties.BaseState; // Importing BaseState

public class BaseState_valueOf_Test {

    @Test
    void testValueOfWithNullState() {
        // Given a null COSName
        COSName nullState = null;

        // When calling valueOf with null
        BaseState result = BaseState.valueOf(nullState);

        // Then it should return BaseState.ON
        assertEquals(BaseState.ON, result, "Expected BaseState.ON when input is null");
    }

    @Test
    void testValueOfWithValidState() {
        // Given a valid COSName representing a state
        COSName validState = COSName.getPDFName("OFF"); // Use the correct method to create a COSName

        // When calling valueOf with a valid COSName
        BaseState result = BaseState.valueOf(validState);

        // Then it should return the corresponding BaseState enum value
        assertEquals(BaseState.OFF, result, "Expected BaseState.OFF for input COSName 'OFF'");
    }

    @Test
    void testValueOfWithInvalidState() {
        // Given a COSName with an invalid state name
        COSName invalidState = COSName.getPDFName("INVALID_STATE"); // Use the correct method to create a COSName

        // When calling valueOf with an invalid COSName
        // Then it should throw an IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            BaseState.valueOf(invalidState);
        }, "Expected IllegalArgumentException for input COSName 'INVALID_STATE'");
    }
}
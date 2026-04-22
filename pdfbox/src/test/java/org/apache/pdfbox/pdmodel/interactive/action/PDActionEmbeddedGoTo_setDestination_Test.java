package org.apache.pdfbox.pdmodel.interactive.action;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDDestination;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDNamedDestination;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDActionEmbeddedGoTo_setDestination_Test {

    // 1. setDestinationWithNamedDestination
    // Scenario: Verifies that setting a PDNamedDestination as the destination completes successfully.
    // Covers branches: Branch 1 (not taken)
    @Test
    void setDestinationWithNamedDestination() throws Exception {
        // Setup:
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        PDDestination d = new PDNamedDestination();

        // Method calls:
        Assertions.assertDoesNotThrow(() -> instance.setDestination(d));
        // Assertions:
        // No exception is thrown.
    }

    // 2. setDestinationWithEmptyPageDestination
    // Scenario: Verifies that setting a PDPageDestination with an empty COSArray completes successfully.
    // Covers branches: Branch 1 (taken), Branch 2 (not taken)
    @Test
    void setDestinationWithEmptyPageDestination() throws Exception {
        // Setup:
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        COSArray cosArray = new COSArray();
        PDDestination d = PDDestination.create(cosArray);

        // Method calls:
        Assertions.assertDoesNotThrow(() -> instance.setDestination(d));
        // Assertions:
        // No exception is thrown.
    }

    // 3. setDestinationWithPageDestinationContainingCOSInteger
    // Scenario: Verifies that setting a PDPageDestination with a COSArray whose first element is a COSInteger completes successfully.
    // Covers branches: Branch 1 (taken), Branch 2 (taken), Branch 3 (not taken)
    @Test
    void setDestinationWithPageDestinationContainingCOSInteger() throws Exception {
        // Setup:
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        List<Integer> integers = new ArrayList<>();
        integers.add(0);
        COSArray cosArray = COSArray.ofCOSIntegers(integers);
        PDDestination d = PDDestination.create(cosArray);

        // Method calls:
        Assertions.assertDoesNotThrow(() -> instance.setDestination(d));
        // Assertions:
        // No exception is thrown.
    }

    // 4. setDestinationWithPageDestinationContainingNonCOSInteger
    // Scenario: Verifies that setting a PDPageDestination with a COSArray whose first element is not a COSInteger throws an IllegalArgumentException.
    // Covers branches: Branch 1 (taken), Branch 2 (taken), Branch 3 (taken)
    @Test
    void setDestinationWithPageDestinationContainingNonCOSInteger() throws Exception {
        // Setup:
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        List<String> names = new ArrayList<>();
        names.add("SomeName");
        COSArray cosArray = COSArray.ofCOSNames(names);
        PDDestination d = PDDestination.create(cosArray);

        // Method calls:
        IllegalArgumentException thrown = Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setDestination(d));
        // Assertions:
        Assertions.assertEquals("Destination of a GoToE action must be an integer", thrown.getMessage());
    }
}
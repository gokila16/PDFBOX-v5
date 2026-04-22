package org.apache.pdfbox.pdmodel.interactive.form;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDChoice_setOptions_1_Test {

    private final PDChoice instance = new PDChoiceImpl(); // Use a concrete implementation of PDChoice

    @Test
    public void happyPathSetOptions() throws Exception {
        List<String> exportValues = new ArrayList<>(Arrays.asList("value1", "value2"));
        List<String> displayValues = new ArrayList<>(Arrays.asList("Display 1", "Display 2"));
        instance.setOptions(exportValues, displayValues);
        Assertions.assertNotNull(instance.getCOSObject().getItem(COSName.OPT));
    }

    @Test
    public void edgeCaseEmptyLists() throws Exception {
        List<String> exportValues = new ArrayList<>();
        List<String> displayValues = new ArrayList<>();
        instance.setOptions(exportValues, displayValues);
        Assertions.assertNull(instance.getCOSObject().getItem(COSName.OPT));
    }

    @Test
    public void exceptionOnDifferentSizes() throws Exception {
        List<String> exportValues = new ArrayList<>(Arrays.asList("value1"));
        List<String> displayValues = new ArrayList<>(Arrays.asList("Display 1", "Display 2"));
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setOptions(exportValues, displayValues));
    }
}
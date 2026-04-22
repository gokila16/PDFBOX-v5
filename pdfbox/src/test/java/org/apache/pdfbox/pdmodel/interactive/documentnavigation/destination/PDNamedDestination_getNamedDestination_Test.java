package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;

public class PDNamedDestination_getNamedDestination_Test
{
    // Assuming PDNamedDestination is a class that exists in the same or an accessible package
    // and has a constructor that takes a COSBase object.
    // For the purpose of this test, we'll define a minimal mock if it's not directly available
    // in the test environment, but the prompt implies it's a production class.
    // If PDNamedDestination is not directly available, this test would fail compilation.
    // Assuming it's available from the PDFBox library.

    // Minimal mock for PDNamedDestination if it were not available, for compilation purposes only.
    // In a real scenario, this would be the actual PDFBox class.
    // private static class PDNamedDestination
    // {
    //     private COSBase namedDestination;
    //
    //     public PDNamedDestination(COSBase namedDestination)
    //     {
    //         this.namedDestination = namedDestination;
    //     }
    //
    //     public String getNamedDestination()
    //     {
    //         if (namedDestination instanceof COSString)
    //         {
    //             return ((COSString) namedDestination).getString();
    //         }
    //         else if (namedDestination instanceof COSName)
    //         {
    //             return ((COSName) namedDestination).getName();
    //         }
    //         return null;
    //     }
    // }

    @Test
    void getNamedDestinationWithCOSString() throws Exception
    {
        // Setup:
        COSString cosString = COSString.parseHex("48656C6C6F"); // "Hello"
        // Assuming PDNamedDestination has a constructor that takes COSBase
        PDNamedDestination instance = new PDNamedDestination(cosString);
        // Method calls:
        String result = instance.getNamedDestination();
        // Assertions:
        Assertions.assertEquals("Hello", result);
    }

    @Test
    void getNamedDestinationWithCOSName() throws Exception
    {
        // Setup:
        // Assuming COSName has a constructor that takes a String
        COSName cosName = new COSName("MyDestination");
        // Assuming PDNamedDestination has a constructor that takes COSBase
        PDNamedDestination instance = new PDNamedDestination(cosName);
        // Method calls:
        String result = instance.getNamedDestination();
        // Assertions:
        Assertions.assertEquals("MyDestination", result);
    }

    @Test
    void getNamedDestinationWithNull() throws Exception
    {
        // Setup:
        // Assuming PDNamedDestination has a constructor that takes COSBase
        PDNamedDestination instance = new PDNamedDestination((COSBase) null);
        // Method calls:
        String result = instance.getNamedDestination();
        // Assertions:
        Assertions.assertNull(result);
    }
}
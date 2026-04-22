package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;

public class PDPageDestination_getPageNumber_Test
{
    // Assuming PDPageFitDestination is a concrete implementation of PDPageDestination
    // that has constructors matching the test setup.
    // For the purpose of this test, we need to define a minimal PDPageFitDestination
    // and PDPageDestination if they are not available in the test environment.
    // However, the hard rules state "Do NOT recreate or redefine any production class."
    // So, we assume these classes are available in the classpath.

    // If PDPageDestination is abstract, and PDPageFitDestination is a concrete subclass,
    // the test setup is valid.
    // We need to ensure PDPageFitDestination has the necessary constructors.
    // For the sake of compilation, I will assume the following structure for PDPageDestination
    // and PDPageFitDestination, which would typically be part of the PDFBox library.

    // Minimal assumed structure for compilation if not present in the environment:
    /*
    abstract static class PDPageDestination
    {
        protected COSArray array;

        public PDPageDestination()
        {
            this.array = new COSArray();
        }

        public PDPageDestination(COSArray array)
        {
            this.array = array;
        }

        public int getPageNumber()
        {
            if (array.size() > 0)
            {
                COSBase page = array.get(0);
                if (page instanceof COSNumber)
                {
                    return ((COSNumber) page).intValue();
                }
                else
                {
                    return -1;
                }
            }
            else
            {
                return -1;
            }
        }
    }

    static class PDPageFitDestination extends PDPageDestination
    {
        public PDPageFitDestination()
        {
            super();
        }

        public PDPageFitDestination(COSArray array)
        {
            super(array);
        }
    }
    */

    @Test
    public void getPageNumber_emptyArray_returnsMinusOne() throws Exception
    {
        PDPageDestination instance = new PDPageFitDestination();
        int result = instance.getPageNumber();
        Assertions.assertEquals(-1, result);
    }

    @Test
    public void getPageNumber_firstElementIsCOSNumber_returnsCorrectValue() throws Exception
    {
        COSArray cosArray = new COSArray();
        COSNumber cosNumber = COSNumber.get("123");
        cosArray.add(cosNumber);
        PDPageDestination instance = new PDPageFitDestination(cosArray);
        int result = instance.getPageNumber();
        Assertions.assertEquals(123, result);
    }

    @Test
    public void getPageNumber_firstElementIsNotCOSNumber_returnsMinusOne() throws Exception
    {
        COSArray cosArray = new COSArray();
        COSDictionary cosDictionary = new COSDictionary();
        cosArray.add(cosDictionary);
        PDPageDestination instance = new PDPageFitDestination(cosArray);
        int result = instance.getPageNumber();
        Assertions.assertEquals(-1, result);
    }
}
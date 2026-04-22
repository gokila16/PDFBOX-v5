package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.lang.IllegalArgumentException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;

public class PDAbstractContentStream_setNonStrokingColor_2_Test
{
    @Test
    void setNonStrokingColor_validParameters_noExceptionThrown() throws IOException
    {
        PDDocument _doc_instance = null;
        PDAbstractContentStream instance = null;
        try
        {
            _doc_instance = new PDDocument();
            PDPage _page_instance = new PDPage();
            _doc_instance.addPage(_page_instance);
            instance = new PDPageContentStream(_doc_instance, _page_instance);
            float c = 0.5f;
            float m = 0.25f;
            float y = 0.75f;
            float k = 0.0f;

            Assertions.assertDoesNotThrow(() -> instance.setNonStrokingColor(c, m, y, k));
        }
        finally
        {
            if (instance != null)
            {
                instance.close();
            }
            if (_doc_instance != null)
            {
                _doc_instance.close();
            }
        }
    }

    @Test
    void setNonStrokingColor_cLessThanZero_throwsIllegalArgumentException() throws IOException
    {
        PDDocument _doc_instance = null;
        PDAbstractContentStream instance = null;
        try
        {
            _doc_instance = new PDDocument();
            PDPage _page_instance = new PDPage();
            _doc_instance.addPage(_page_instance);
            instance = new PDPageContentStream(_doc_instance, _page_instance);
            float c = -0.1f;
            float m = 0.5f;
            float y = 0.5f;
            float k = 0.5f;

            IllegalArgumentException thrownException = Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(c, m, y, k));
            Assertions.assertTrue(thrownException.getMessage().contains("Parameters must be within 0..1"));
            Assertions.assertTrue(thrownException.getMessage().contains("(-0.10,0.50,0.50,0.50)"));
        }
        finally
        {
            if (instance != null)
            {
                instance.close();
            }
            if (_doc_instance != null)
            {
                _doc_instance.close();
            }
        }
    }

    @Test
    void setNonStrokingColor_kGreaterThanOne_throwsIllegalArgumentException() throws IOException
    {
        PDDocument _doc_instance = null;
        PDAbstractContentStream instance = null;
        try
        {
            _doc_instance = new PDDocument();
            PDPage _page_instance = new PDPage();
            _doc_instance.addPage(_page_instance);
            instance = new PDPageContentStream(_doc_instance, _page_instance);
            float c = 0.5f;
            float m = 0.5f;
            float y = 0.5f;
            float k = 1.1f;

            IllegalArgumentException thrownException = Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(c, m, y, k));
            Assertions.assertTrue(thrownException.getMessage().contains("Parameters must be within 0..1"));
            Assertions.assertTrue(thrownException.getMessage().contains("(0.50,0.50,0.50,1.10)"));
        }
        finally
        {
            if (instance != null)
            {
                instance.close();
            }
            if (_doc_instance != null)
            {
                _doc_instance.close();
            }
        }
    }
}
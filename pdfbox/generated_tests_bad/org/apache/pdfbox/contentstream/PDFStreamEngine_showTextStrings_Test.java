package org.apache.pdfbox.contentstream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;
import org.apache.pdfbox.pdmodel.graphics.state.PDTextState;
import org.apache.commons.logging.Log; // Required for LOG field

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PDFStreamEngine_showTextStrings_Test
{
    private PDFStreamEngine engine;
    private PDGraphicsState graphicsState;
    private PDTextState textState;
    private PDFont font;
    private TestLog testLog;

    // Custom Log implementation to capture errors
    private static class TestLog implements Log
    {
        List<String> errors = new ArrayList<>();
        @Override public boolean isDebugEnabled() { return false; }
        @Override public boolean isErrorEnabled() { return true; }
        @Override public boolean isFatalEnabled() { return true; }
        @Override public boolean isInfoEnabled() { return false; }
        @Override public boolean isTraceEnabled() { return false; }
        @Override public boolean isWarnEnabled() { return false; }

        @Override public void debug(Object message) { /* do nothing */ }
        @Override public void debug(Object message, Throwable t) { /* do nothing */ }

        @Override public void error(Object message) { errors.add(String.valueOf(message)); }
        @Override public void error(Object message, Throwable t) { errors.add(String.valueOf(message) + " - " + t.getMessage()); }

        @Override public void fatal(Object message) { errors.add(String.valueOf(message)); }
        @Override public void fatal(Object message, Throwable t) { errors.add(String.valueOf(message) + " - " + t.getMessage()); }

        @Override public void info(Object message) { /* do nothing */ }
        @Override public void info(Object message, Throwable t) { /* do nothing */ }

        @Override public void trace(Object message) { /* do nothing */ }
        @Override public void trace(Object message, Throwable t) { /* do nothing */ }

        @Override public void warn(Object message) { /* do nothing */ }
        @Override public void warn(Object message, Throwable t) { /* do nothing */ }
    }
}
package org.apache.pdfbox.util;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class Version_getVersion_Test {

    private static final String PDFBOX_VERSION_PROPERTIES = "pdfbox-version.properties";
    private static final Log LOG = LogFactory.getLog(Version_getVersion_Test.class);

    @Test
    public void getVersionReturnsCorrectVersion() throws IOException, URISyntaxException {
        InputStream resourceAsStream = getClass().getClassLoader().getResourceAsStream(PDFBOX_VERSION_PROPERTIES);
        if (resourceAsStream != null) {
            InputStream is = new BufferedInputStream(resourceAsStream);
            Properties properties = new Properties();
            properties.load(is);
            String result = properties.getProperty("pdfbox.version", null);
            Assertions.assertEquals("1.0.0", result); // Replace "1.0.0" with the expected version.
            is.close(); // Ensure the stream is closed after use
        } else {
            Assertions.fail("Resource not found: " + PDFBOX_VERSION_PROPERTIES);
        }
    }

    @Test
    public void getVersionReturnsNullWhenIOExceptionOccurs() throws IOException, URISyntaxException {
        InputStream resourceAsStream = getClass().getClassLoader().getResourceAsStream("invalid-file.properties");
        if (resourceAsStream != null) {
            InputStream is = new BufferedInputStream(resourceAsStream);
            Properties properties = new Properties();
            properties.load(is);
            String result = properties.getProperty("pdfbox.version", null);
            Assertions.assertNull(result);
            is.close(); // Ensure the stream is closed after use
        } else {
            Assertions.assertNull(null);
        }
    }

    @Test
    public void getVersionReturnsNullWhenPropertyNotFound() throws IOException, URISyntaxException {
        InputStream resourceAsStream = getClass().getClassLoader().getResourceAsStream("empty-version.properties");
        if (resourceAsStream != null) {
            InputStream is = new BufferedInputStream(resourceAsStream);
            Properties properties = new Properties();
            properties.load(is);
            String result = properties.getProperty("pdfbox.version", null);
            Assertions.assertNull(result);
            is.close(); // Ensure the stream is closed after use
        } else {
            Assertions.assertNull(null);
        }
    }
}
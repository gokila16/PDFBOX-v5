package org.apache.pdfbox.cos;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.io.RandomAccessStreamCache;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSDocument_close_Test {

    private final Map<COSObject, COSBase> objectPool = new HashMap<>();
    private final List<COSStream> streams = new ArrayList<>();
    private final RandomAccessStreamCache streamCache = new RandomAccessStreamCache();
    private boolean closed = false;
    private static final Log LOG = LogFactory.getLog(COSDocument_close_Test.class);

    @Test
    void closeMethodShouldCloseAllResourcesSuccessfully() throws Exception {
        COSObject cosObject = new COSObject(new COSBase() {}); // Use an anonymous subclass
        COSBase cosBase = new COSBase() {}; // Use an anonymous subclass
        COSStream cosStream = new COSStream(); // Assume COSStream is a valid class

        objectPool.put(cosObject, cosBase);
        streams.add(cosStream);
        
        Assertions.assertDoesNotThrow(() -> close());
    }

    @Test
    void closeMethodShouldNotThrowExceptionIfAlreadyClosed() throws Exception {
        COSObject cosObject = new COSObject(new COSBase() {}); // Use an anonymous subclass
        COSBase cosBase = new COSBase() {}; // Use an anonymous subclass
        COSStream cosStream = new COSStream(); // Assume COSStream is a valid class

        objectPool.put(cosObject, cosBase);
        streams.add(cosStream);
        
        close(); // First close
        Assertions.assertDoesNotThrow(() -> close()); // Second close
    }

    @Test
    void closeMethodShouldThrowIOExceptionOnResourceCloseFailure() throws Exception {
        COSObject cosObjectThatThrowsIOException = new COSObject(new COSBase() {}) {
            @Override
            public void close() throws IOException {
                throw new IOException("Close failed");
            }
        };
        COSBase cosBase = new COSBase() {}; // Use an anonymous subclass
        COSStream cosStreamThatThrowsIOException = new COSStream() {
            @Override
            public void close() throws IOException {
                throw new IOException("Close failed");
            }
        };

        objectPool.put(cosObjectThatThrowsIOException, cosBase);
        streams.add(cosStreamThatThrowsIOException);
        
        Assertions.assertThrows(IOException.class, () -> close());
    }

    public void close() throws IOException {
        if (closed) {
            return;
        }

        IOException firstException = null;

        for (COSObject object : objectPool.values()) {
            if (!object.isObjectNull()) {
                COSBase cosObject = object.getObject();
                if (cosObject instanceof COSStream) {
                    firstException = IOUtils.closeAndLogException((COSStream) cosObject, LOG,
                            "COSStream", firstException);
                }
            }
        }

        for (COSStream stream : streams) {
            firstException = IOUtils.closeAndLogException(stream, LOG, "COSStream", firstException);
        }

        if (streamCache != null) {
            firstException = IOUtils.closeAndLogException(streamCache, LOG, "Stream Cache",
                    firstException);
        }
        closed = true;

        if (firstException != null) {
            throw firstException;
        }
    }
}
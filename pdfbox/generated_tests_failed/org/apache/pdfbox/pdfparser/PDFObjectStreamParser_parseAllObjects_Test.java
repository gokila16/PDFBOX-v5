package org.apache.pdfbox.pdfparser;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSObjectKey;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class PDFObjectStreamParser_parseAllObjects_Test {

    @Test
    public void parseAllObjects_happyPath_multipleDistinctObjects() throws IOException, URISyntaxException {
        // Setup:
        // COSDictionary dictionary = new COSDictionary(); // Removed: not used correctly
        COSDocument document = new COSDocument(); // Fixed: Use no-arg constructor for COSDocument
        byte[] data = Files.readAllBytes(Paths.get(getClass().getClassLoader().getResource("object_stream_simple.bin").toURI()));
        // RandomAccessRead randomAccessRead = new RandomAccessReadBuffer(data); // Removed: no longer directly used
        COSStream stream = new COSStream(); // Fixed: Create an empty COSStream
        try (OutputStream os = stream.createOutputStream()) { // Fixed: Write data to the stream
            os.write(data);
        }
        // Set /N and /First for the object stream, as required by PDFObjectStreamParser
        stream.setInt(COSName.N, 2); // Assuming 2 objects based on assertions
        stream.setInt(COSName.FIRST, 0); // Assuming first object starts at offset 0
        PDFObjectStreamParser parser = new PDFObjectStreamParser(stream, document);

        // Method calls:
        Map<COSObjectKey, COSBase> result = parser.parseAllObjects();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size()); // Assuming two objects in simple.bin
        Assertions.assertTrue(result.containsKey(new COSObjectKey(1, 0))); // Assuming object number 1, generation 0
        Assertions.assertTrue(result.get(new COSObjectKey(1, 0)) instanceof COSInteger);
        Assertions.assertEquals(10, ((COSInteger) result.get(new COSObjectKey(1, 0))).intValue());
        Assertions.assertTrue(result.containsKey(new COSObjectKey(2, 0))); // Assuming object number 2, generation 0
        Assertions.assertTrue(result.get(new COSObjectKey(2, 0)) instanceof COSInteger);
        Assertions.assertEquals(20, ((COSInteger) result.get(new COSObjectKey(2, 0))).intValue());
    }

    @Test
    public void parseAllObjects_emptyObjectStream() throws IOException, URISyntaxException {
        // Setup:
        // COSDictionary dictionary = new COSDictionary(); // Removed
        COSDocument document = new COSDocument(); // Fixed
        byte[] data = Files.readAllBytes(Paths.get(getClass().getClassLoader().getResource("object_stream_empty.bin").toURI()));
        // RandomAccessRead randomAccessRead = new RandomAccessReadBuffer(data); // Removed
        COSStream stream = new COSStream(); // Fixed
        try (OutputStream os = stream.createOutputStream()) {
            os.write(data);
        }
        stream.setInt(COSName.N, 0); // Empty stream, 0 objects
        stream.setInt(COSName.FIRST, 0); // First object offset (irrelevant if N=0)
        PDFObjectStreamParser parser = new PDFObjectStreamParser(stream, document);

        // Method calls:
        Map<COSObjectKey, COSBase> result = parser.parseAllObjects();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    public void parseAllObjects_indexNeeded_skipsMismatchedIndex() throws IOException, URISyntaxException {
        // Setup:
        // COSDictionary dictionary = new COSDictionary(); // Removed
        COSDocument document = new COSDocument(); // Fixed
        byte[] data = Files.readAllBytes(Paths.get(getClass().getClassLoader().getResource("object_stream_indexed_mismatch.bin").toURI()));
        // RandomAccessRead randomAccessRead = new RandomAccessReadBuffer(data); // Removed
        COSStream stream = new COSStream(); // Fixed
        try (OutputStream os = stream.createOutputStream()) {
            os.write(data);
        }
        stream.setInt(COSName.N, 2); // Assuming 2 objects declared, one skipped
        stream.setInt(COSName.FIRST, 0); // Assuming first object starts at offset 0
        PDFObjectStreamParser parser = new PDFObjectStreamParser(stream, document);

        // Method calls:
        Map<COSObjectKey, COSBase> result = parser.parseAllObjects();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size()); // Assuming one object is valid, one is skipped
        Assertions.assertTrue(result.containsKey(new COSObjectKey(1, 0))); // Assuming object 1 is valid
        Assertions.assertFalse(result.containsKey(new COSObjectKey(2, 0))); // Assuming object 2 was skipped
    }

    @Test
    public void parseAllObjects_indexNeeded_parsesMatchingIndex() throws IOException, URISyntaxException {
        // Setup:
        // COSDictionary dictionary = new COSDictionary(); // Removed
        COSDocument document = new COSDocument(); // Fixed
        byte[] data = Files.readAllBytes(Paths.get(getClass().getClassLoader().getResource("object_stream_indexed_match.bin").toURI()));
        // RandomAccessRead randomAccessRead = new RandomAccessReadBuffer(data); // Removed
        COSStream stream = new COSStream(); // Fixed
        try (OutputStream os = stream.createOutputStream()) {
            os.write(data);
        }
        stream.setInt(COSName.N, 2); // Assuming 2 objects
        stream.setInt(COSName.FIRST, 0); // Assuming first object starts at offset 0
        PDFObjectStreamParser parser = new PDFObjectStreamParser(stream, document);

        // Method calls:
        Map<COSObjectKey, COSBase> result = parser.parseAllObjects();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size()); // Assuming two objects, both parsed
        Assertions.assertTrue(result.containsKey(new COSObjectKey(1, 0)));
        Assertions.assertTrue(result.containsKey(new COSObjectKey(2, 0)));
    }

    @Test
    public void parseAllObjects_skipsToCorrectObjectOffset() throws IOException, URISyntaxException {
        // Setup:
        // COSDictionary dictionary = new COSDictionary(); // Removed
        COSDocument document = new COSDocument(); // Fixed
        byte[] data = Files.readAllBytes(Paths.get(getClass().getClassLoader().getResource("object_stream_with_gaps.bin").toURI()));
        // RandomAccessRead randomAccessRead = new RandomAccessReadBuffer(data); // Removed
        COSStream stream = new COSStream(); // Fixed
        try (OutputStream os = stream.createOutputStream()) {
            os.write(data);
        }
        stream.setInt(COSName.N, 2); // Assuming 2 objects
        stream.setInt(COSName.FIRST, 0); // Assuming first object starts at offset 0
        PDFObjectStreamParser parser = new PDFObjectStreamParser(stream, document);

        // Method calls:
        Map<COSObjectKey, COSBase> result = parser.parseAllObjects();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size()); // Assuming two objects, correctly parsed after skips
        Assertions.assertTrue(result.containsKey(new COSObjectKey(1, 0)));
        Assertions.assertTrue(result.containsKey(new COSObjectKey(2, 0)));
    }

    @Test
    public void parseAllObjects_handlesNullParsedObject() throws IOException, URISyntaxException {
        // Setup:
        // COSDictionary dictionary = new COSDictionary(); // Removed
        COSDocument document = new COSDocument(); // Fixed
        byte[] data = Files.readAllBytes(Paths.get(getClass().getClassLoader().getResource("object_stream_null_object.bin").toURI()));
        // RandomAccessRead randomAccessRead = new RandomAccessReadBuffer(data); // Removed
        COSStream stream = new COSStream(); // Fixed
        try (OutputStream os = stream.createOutputStream()) {
            os.write(data);
        }
        stream.setInt(COSName.N, 2); // Assuming 2 objects, one null
        stream.setInt(COSName.FIRST, 0); // Assuming first object starts at offset 0
        PDFObjectStreamParser parser = new PDFObjectStreamParser(stream, document);

        // Method calls:
        Map<COSObjectKey, COSBase> result = parser.parseAllObjects();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size()); // Assuming one object is null, one is valid
        Assertions.assertTrue(result.containsKey(new COSObjectKey(1, 0))); // Assuming object 1 is valid
        Assertions.assertFalse(result.containsKey(new COSObjectKey(2, 0))); // Assuming object 2 was null
    }

    @Test
    public void parseAllObjects_throwsIOException_onCorruptStream() throws URISyntaxException {
        // Setup:
        COSDocument document = new COSDocument(); // Fixed
        byte[] data; // Declare data here
        COSStream stream = new COSStream(); // Fixed
        try { // Wrap setup code that can throw IOException
            data = Files.readAllBytes(Paths.get(getClass().getClassLoader().getResource("object_stream_corrupt.bin").toURI()));
            try (OutputStream os = stream.createOutputStream()) {
                os.write(data);
            }
        } catch (IOException e) {
            // If setup fails with IOException, the test itself should fail.
            // This IOException is not the one being asserted by Assertions.assertThrows.
            Assertions.fail("Failed to set up test data or stream: " + e.getMessage());
            return; // Exit the test method if setup fails
        }
        stream.setInt(COSName.N, 1); // Assuming at least one object was intended
        stream.setInt(COSName.FIRST, 0); // Assuming first object starts at offset 0
        PDFObjectStreamParser parser = new PDFObjectStreamParser(stream, document);

        // Method calls:
        Assertions.assertThrows(IOException.class, () -> parser.parseAllObjects());
    }
}
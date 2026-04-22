package com.example.fontprovider;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

public class FileSystemFontProviderTest {

    @TempDir
    Path tempDir;

    private FileSystemFontProvider fontProvider;

    @BeforeEach
    void setUp() {
        fontProvider = new FileSystemFontProvider(tempDir);
    }

    @Test
    void testNoFontsFoundInEmptyDirectory() throws IOException {
        Set<Path> fonts = fontProvider.getAvailableFonts();
        assertTrue(fonts.isEmpty(), "Should find no fonts in an empty directory.");
    }

    @Test
    void testSingleTtfFontFound() throws IOException {
        Path fontFile = tempDir.resolve("testfont.ttf");
        Files.createFile(fontFile);

        Set<Path> fonts = fontProvider.getAvailableFonts();
        assertEquals(1, fonts.size(), "Should find exactly one font.");
        assertTrue(fonts.contains(fontFile), "Should contain the created .ttf font file.");
    }

    @Test
    void testSingleOtfFontFound() throws IOException {
        Path fontFile = tempDir.resolve("anotherfont.otf");
        Files.createFile(fontFile);

        Set<Path> fonts = fontProvider.getAvailableFonts();
        assertEquals(1, fonts.size(), "Should find exactly one font.");
        assertTrue(fonts.contains(fontFile), "Should contain the created .otf font file.");
    }

    @Test
    void testMultipleFontsFound() throws IOException {
        Path font1 = tempDir.resolve("font1.ttf");
        Path font2 = tempDir.resolve("font2.otf");
        Path font3 = tempDir.resolve("font3.woff");
        Files.createFile(font1);
        Files.createFile(font2);
        Files.createFile(font3);

        Set<Path> fonts = fontProvider.getAvailableFonts();
        assertEquals(3, fonts.size(), "Should find three fonts.");
        assertTrue(fonts.contains(font1));
        assertTrue(fonts.contains(font2));
        assertTrue(fonts.contains(font3));
    }

    @Test
    void testNonFontFilesAreIgnored() throws IOException {
        Path fontFile = tempDir.resolve("validfont.ttf");
        Path textFile = tempDir.resolve("document.txt");
        Path imageFile = tempDir.resolve("image.png");
        Files.createFile(fontFile);
        Files.createFile(textFile);
        Files.createFile(imageFile);

        Set<Path> fonts = fontProvider.getAvailableFonts();
        assertEquals(1, fonts.size(), "Should only find the font file.");
        assertTrue(fonts.contains(fontFile));
        assertFalse(fonts.contains(textFile));
        assertFalse(fonts.contains(imageFile));
    }

    @Test
    void testSubdirectoriesAreIgnored() throws IOException {
        Path subDir = tempDir.resolve("subfonts");
        Files.createDirectory(subDir);
        Path fontInSubDir = subDir.resolve("nestedfont.ttf");
        Files.createFile(fontInSubDir);

        Path fontInRoot = tempDir.resolve("rootfont.ttf");
        Files.createFile(fontInRoot);

        Set<Path> fonts = fontProvider.getAvailableFonts();
        assertEquals(1, fonts.size(), "Should only find fonts in the root directory.");
        assertTrue(fonts.contains(fontInRoot));
        assertFalse(fonts.contains(fontInSubDir));
    }
}
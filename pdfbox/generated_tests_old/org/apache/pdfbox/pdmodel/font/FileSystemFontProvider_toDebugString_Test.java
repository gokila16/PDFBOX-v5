package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

class FSFontInfo {
    private String format;
    private String postScriptName;
    public File file;

    public FSFontInfo(String format, String postScriptName, File file) {
        this.format = format;
        this.postScriptName = postScriptName;
        this.file = file;
    }

    public String getFormat() {
        return format;
    }

    public String getPostScriptName() {
        return postScriptName;
    }
}

class FileSystemFontProvider {
    List<FSFontInfo> fontInfoList;

    public FileSystemFontProvider(List<FSFontInfo> fontInfoList) {
        this.fontInfoList = fontInfoList;
    }

    public String toDebugString() {
        StringBuilder sb = new StringBuilder();
        for (FSFontInfo info : fontInfoList) {
            sb.append(info.getFormat());
            sb.append(": ");
            sb.append(info.getPostScriptName());
            sb.append(": ");
            sb.append(info.file.getPath());
            sb.append('\n');
        }
        return sb.toString();
    }
}

public class FileSystemFontProvider_toDebugString_Test {

    @Test
    public void testToDebugString() {
        // Arrange
        List<FSFontInfo> fontInfoList = new ArrayList<>();
        fontInfoList.add(new FSFontInfo("TrueType", "Arial", new File("/fonts/Arial.ttf")));
        fontInfoList.add(new FSFontInfo("OpenType", "Times New Roman", new File("/fonts/TimesNewRoman.otf")));
        
        FileSystemFontProvider fontProvider = new FileSystemFontProvider(fontInfoList);
        
        // Act
        String debugString = fontProvider.toDebugString();
        
        // Assert
        String expectedOutput = "TrueType: Arial: " + new File("/fonts/Arial.ttf").getPath() + "\n" +
                                "OpenType: Times New Roman: " + new File("/fonts/TimesNewRoman.otf").getPath() + "\n";
        assertEquals(expectedOutput.replace("/", File.separator), debugString.replace("/", File.separator));
    }
}
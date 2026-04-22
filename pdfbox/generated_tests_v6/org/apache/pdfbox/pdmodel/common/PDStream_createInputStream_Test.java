package org.apache.pdfbox.pdmodel.common;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.filter.DecodeOptions;
import org.apache.pdfbox.filter.Filter;
import org.apache.pdfbox.filter.FilterFactory;
import org.apache.pdfbox.io.RandomAccessInputStream;
import org.apache.pdfbox.io.RandomAccessRead;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class PDStream_createInputStream_Test {

    @Test
    public void createInputStream_withValidStopFilters_returnsFilteredStream() throws IOException, URISyntaxException {
        List<String> stopFilters = new ArrayList<>(Collections.singletonList("flate"));
        File file = new File(getClass().getClassLoader().getResource("input/FC60_Times.pdf").toURI());
        InputStream expectedStream = file.createInputStream(stopFilters);
        InputStream actualStream = createInputStream(stopFilters);
        Assertions.assertNotNull(actualStream);
        Assertions.assertNotEquals(expectedStream, actualStream);
    }

    @Test
    public void createInputStream_withEmptyStopFilters_returnsUnfilteredStream() throws IOException, URISyntaxException {
        List<String> stopFilters = new ArrayList<>();
        File file = new File(getClass().getClassLoader().getResource("input/FC60_Times.pdf").toURI());
        InputStream expectedStream = file.createInputStream(Collections.emptyList());
        InputStream actualStream = createInputStream(stopFilters);
        Assertions.assertNotNull(actualStream);
        Assertions.assertEquals(expectedStream, actualStream);
    }

    @Test
    public void createInputStream_withNullStopFilters_throwsNullPointerException() {
        Assertions.assertThrows(NullPointerException.class, () -> createInputStream(null));
    }

    public InputStream createInputStream(List<String> stopFilters) throws IOException {
        InputStream is = stream.createRawInputStream();
        List<Filter> someFilters = new ArrayList<>();
        List<COSName> filters = getFilters();
        for (COSName nextFilter : filters) {
            if (stopFilters != null && stopFilters.contains(nextFilter.getName())) {
                break;
            }
            someFilters.add(FilterFactory.INSTANCE.getFilter(nextFilter));
        }
        if (someFilters.isEmpty()) {
            return is;
        }
        RandomAccessRead decoded = someFilters.get(0).decode(is, someFilters, getCOSObject(),
                DecodeOptions.DEFAULT, null);
        return new RandomAccessInputStream(decoded);
    }
}
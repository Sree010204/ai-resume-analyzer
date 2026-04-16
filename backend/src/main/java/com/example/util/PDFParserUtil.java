package com.example.backend.util;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.InputStream;

public class PDFParserUtil {

    public static String extractText(InputStream fileStream) throws Exception {

        PDDocument document = PDDocument.load(fileStream);

        PDFTextStripper stripper = new PDFTextStripper();

        String text = stripper.getText(document);

        document.close();

        return text;

    }

}
package com.example.sunat.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class CdrParser {

    public static class CdrInfo {
        private final String code;
        private final String description;

        public CdrInfo(String code, String description) {
            this.code = code;
            this.description = description;
        }

        public String getCode() {
            return code;
        }

        public String getDescription() {
            return description;
        }
    }

    /**
     * Unzips the CDR ZIP bytes, extracts the UBL XML, and parses the ResponseCode and Description.
     * 
     * @param zipBytes The raw ZIP bytes returned by SUNAT.
     * @return CdrInfo containing code and description, or null if parsing fails.
     */
    public static CdrInfo parseCdr(byte[] zipBytes) {
        if (zipBytes == null || zipBytes.length == 0) {
            return null;
        }
        try (ZipInputStream zis = new ZipInputStream(new ByteArrayInputStream(zipBytes))) {
            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                if (entry.getName().toLowerCase().endsWith(".xml")) {
                    ByteArrayOutputStream bos = new ByteArrayOutputStream();
                    byte[] buffer = new byte[1024];
                    int len;
                    while ((len = zis.read(buffer)) > 0) {
                        bos.write(buffer, 0, len);
                    }
                    String xml = bos.toString(StandardCharsets.UTF_8.name());
                    
                    // Extract ResponseCode using namespace-tolerant regex
                    String code = null;
                    Pattern codePattern = Pattern.compile("<[^:>]*:?ResponseCode[^>]*>(.*?)</[^:>]*:?ResponseCode>", Pattern.DOTALL);
                    Matcher codeMatcher = codePattern.matcher(xml);
                    if (codeMatcher.find()) {
                        code = codeMatcher.group(1).trim();
                    }
                    
                    // Extract Description using namespace-tolerant regex
                    String description = null;
                    Pattern descPattern = Pattern.compile("<[^:>]*:?Description[^>]*>(.*?)</[^:>]*:?Description>", Pattern.DOTALL);
                    Matcher descMatcher = descPattern.matcher(xml);
                    if (descMatcher.find()) {
                        description = descMatcher.group(1).trim();
                    }
                    
                    return new CdrInfo(code, description);
                }
            }
        } catch (IOException e) {
            // fallback
        }
        return null;
    }
}

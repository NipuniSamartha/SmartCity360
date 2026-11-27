package com.smartcity.pattern.decorator;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/**
 * Concrete Decorator 3: Compression Layer (Part A).
 * Applies GZIP compression to reduce bandwidth consumption for high-frequency smart meter updates.
 */
public class CompressionDecorator extends DataStreamSecurityDecorator {

    private static final String PREFIX = "SC360-GZIP::";

    public CompressionDecorator(DataStream wrappedStream) {
        super(wrappedStream);
    }

    @Override
    public String writeData(String rawData) {
        // First process through inner layers
        String innerData = wrappedStream.writeData(rawData);

        try {
            byte[] inputBytes = innerData.getBytes(StandardCharsets.UTF_8);
            ByteArrayOutputStream byteStream = new ByteArrayOutputStream();
            try (GZIPOutputStream gzipStream = new GZIPOutputStream(byteStream)) {
                gzipStream.write(inputBytes);
            }

            byte[] compressedBytes = byteStream.toByteArray();
            String compressedBase64 = Base64.getEncoder().encodeToString(compressedBytes);

            return PREFIX + compressedBase64;
        } catch (IOException e) {
            throw new RuntimeException("Compression failure in CompressionDecorator: " + e.getMessage(), e);
        }
    }

    @Override
    public String readData(String securedData) {
        if (securedData == null || !securedData.startsWith(PREFIX)) {
            throw new SecurityException("Decompression Error: Missing SC360-GZIP envelope prefix.");
        }

        try {
            String base64Payload = securedData.substring(PREFIX.length());
            byte[] compressedBytes = Base64.getDecoder().decode(base64Payload);

            ByteArrayInputStream byteStream = new ByteArrayInputStream(compressedBytes);
            ByteArrayOutputStream decompressedStream = new ByteArrayOutputStream();

            try (GZIPInputStream gzipStream = new GZIPInputStream(byteStream)) {
                byte[] buffer = new byte[1024];
                int len;
                while ((len = gzipStream.read(buffer)) != -1) {
                    decompressedStream.write(buffer, 0, len);
                }
            }

            String decompressedPlaintext = decompressedStream.toString(StandardCharsets.UTF_8);

            // Delegate to inner decorator/component
            return wrappedStream.readData(decompressedPlaintext);
        } catch (IOException e) {
            throw new SecurityException("Decompression failure in CompressionDecorator: " + e.getMessage(), e);
        }
    }

    @Override
    public List<String> getSecurityLayers() {
        List<String> layers = super.getSecurityLayers();
        layers.add("Compression Layer [GZIP Binary Stream Deflate Compression]");
        return layers;
    }
}

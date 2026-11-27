package com.smartcity.test;

import com.smartcity.pattern.decorator.AuthenticationDecorator;
import com.smartcity.pattern.decorator.CompressionDecorator;
import com.smartcity.pattern.decorator.DataStream;
import com.smartcity.pattern.decorator.EncryptionDecorator;
import com.smartcity.pattern.decorator.EnergyMeterDataStream;
import com.smartcity.pattern.decorator.StreamPipelineBuilder;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test suite for Part A - Decorator Pattern.
 * Verifies that security layers wrap the baseline stream transparently and reversibly.
 */
public class DecoratorPatternTest {

    private static final String SAMPLE_PAYLOAD = "{\"meterId\":\"MTR-TEST-001\",\"activePowerKw\":450.5,\"voltageV\":400.0}";

    @Test
    @DisplayName("Test Base EnergyMeterDataStream without decorators")
    public void testBaseStream() {
        DataStream stream = new EnergyMeterDataStream("MTR-TEST-001");
        assertEquals("MTR-TEST-001", stream.getStreamId());
        assertEquals(SAMPLE_PAYLOAD, stream.writeData(SAMPLE_PAYLOAD));
        assertEquals(SAMPLE_PAYLOAD, stream.readData(SAMPLE_PAYLOAD));
        assertEquals(1, stream.getSecurityLayers().size());
    }

    @Test
    @DisplayName("Test AuthenticationDecorator adds HMAC-SHA256 signature and verifies correctly")
    public void testAuthenticationDecorator() {
        DataStream base = new EnergyMeterDataStream("MTR-TEST-001");
        DataStream authStream = new AuthenticationDecorator(base);

        String secured = authStream.writeData(SAMPLE_PAYLOAD);
        assertTrue(secured.startsWith("SC360-AUTH::"));
        assertTrue(secured.contains("::PAYLOAD::"));

        String decoded = authStream.readData(secured);
        assertEquals(SAMPLE_PAYLOAD, decoded);
    }

    @Test
    @DisplayName("Test AuthenticationDecorator detects payload tampering")
    public void testAuthenticationDecoratorTampering() {
        DataStream base = new EnergyMeterDataStream("MTR-TEST-001");
        DataStream authStream = new AuthenticationDecorator(base);

        String secured = authStream.writeData(SAMPLE_PAYLOAD);
        // Tamper with ciphertext / payload
        String tampered = secured + "_TAMPERED";

        assertThrows(SecurityException.class, () -> authStream.readData(tampered));
    }

    @Test
    @DisplayName("Test EncryptionDecorator encrypts with AES and decrypts reversibly")
    public void testEncryptionDecorator() {
        DataStream base = new EnergyMeterDataStream("MTR-TEST-001");
        DataStream encStream = new EncryptionDecorator(base);

        String secured = encStream.writeData(SAMPLE_PAYLOAD);
        assertTrue(secured.startsWith("SC360-ENC::"));
        assertNotEquals(SAMPLE_PAYLOAD, secured);

        String decrypted = encStream.readData(secured);
        assertEquals(SAMPLE_PAYLOAD, decrypted);
    }

    @Test
    @DisplayName("Test CompressionDecorator compresses using GZIP and decompresses accurately")
    public void testCompressionDecorator() {
        DataStream base = new EnergyMeterDataStream("MTR-TEST-001");
        DataStream compStream = new CompressionDecorator(base);

        String secured = compStream.writeData(SAMPLE_PAYLOAD);
        assertTrue(secured.startsWith("SC360-GZIP::"));

        String decompressed = compStream.readData(secured);
        assertEquals(SAMPLE_PAYLOAD, decompressed);
    }

    @Test
    @DisplayName("Test Full Composed Security Stack (Base + Compression + Encryption + Authentication)")
    public void testFullPipelineComposition() {
        DataStream pipeline = StreamPipelineBuilder.forMeter("MTR-TEST-001")
                .withCompression()
                .withEncryption()
                .withAuthentication()
                .build();

        List<String> layers = pipeline.getSecurityLayers();
        assertEquals(4, layers.size());
        assertTrue(layers.get(0).contains("Base Stream"));
        assertTrue(layers.get(1).contains("Compression"));
        assertTrue(layers.get(2).contains("Encryption"));
        assertTrue(layers.get(3).contains("Authentication"));

        String outbound = pipeline.writeData(SAMPLE_PAYLOAD);
        assertTrue(outbound.startsWith("SC360-AUTH::"));

        String inbound = pipeline.readData(outbound);
        assertEquals(SAMPLE_PAYLOAD, inbound);
    }
}

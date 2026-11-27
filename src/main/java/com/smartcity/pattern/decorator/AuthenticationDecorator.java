package com.smartcity.pattern.decorator;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;
import java.util.List;

/**
 * Concrete Decorator 1: Authentication Layer (Part A).
 * Prepends an HMAC-SHA256 authentication header to ensure message integrity and origin authenticity.
 * 
 * In read mode, verifies the cryptographic signature before proceeding to decode inner layers.
 */
public class AuthenticationDecorator extends DataStreamSecurityDecorator {

    private static final String SECRET_KEY = "SmartCity360@EnergyGridSecureTokenKey2026!";
    private static final String HEADER_PREFIX = "SC360-AUTH::";
    private static final String HEADER_DELIMITER = "::PAYLOAD::";

    public AuthenticationDecorator(DataStream wrappedStream) {
        super(wrappedStream);
    }

    @Override
    public String writeData(String rawData) {
        // First process through any inner wrapped decorators
        String innerData = wrappedStream.writeData(rawData);

        // Compute HMAC signature on inner payload
        String signature = generateHmac(innerData);

        // Package with authentication envelope
        return HEADER_PREFIX + signature + HEADER_DELIMITER + innerData;
    }

    @Override
    public String readData(String securedData) {
        if (securedData == null || !securedData.startsWith(HEADER_PREFIX)) {
            throw new SecurityException("Authentication Error: Missing or invalid SC360-AUTH header prefix.");
        }

        int delimiterIdx = securedData.indexOf(HEADER_DELIMITER);
        if (delimiterIdx == -1) {
            throw new SecurityException("Authentication Error: Corrupt stream packet structure.");
        }

        String signatureReceived = securedData.substring(HEADER_PREFIX.length(), delimiterIdx);
        String payload = securedData.substring(delimiterIdx + HEADER_DELIMITER.length());

        String expectedSignature = generateHmac(payload);
        if (!MessageDigest.isEqual(signatureReceived.getBytes(StandardCharsets.UTF_8), 
                                   expectedSignature.getBytes(StandardCharsets.UTF_8))) {
            throw new SecurityException("Authentication Failed: Cryptographic HMAC signature verification failed. " +
                                        "Payload may have been altered or intercepted.");
        }

        // Delegate unwrapped payload to inner stream
        return wrappedStream.readData(payload);
    }

    @Override
    public List<String> getSecurityLayers() {
        List<String> layers = super.getSecurityLayers();
        layers.add("Authentication Layer [HMAC-SHA256 Origin Verification & Integrity]");
        return layers;
    }

    private String generateHmac(String data) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            SecretKeySpec secretKey = new SecretKeySpec(SECRET_KEY.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
            mac.init(secretKey);
            byte[] hmacBytes = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
            return Base64.getUrlEncoder().withoutPadding().encodeToString(hmacBytes);
        } catch (Exception e) {
            throw new RuntimeException("HMAC computation error in AuthenticationDecorator", e);
        }
    }
}

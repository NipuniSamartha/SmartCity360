package com.smartcity.pattern.decorator;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.List;

/**
 * Concrete Decorator 2: Encryption Layer (Part A).
 * Applies AES/CBC/PKCS5Padding symmetric encryption with an initialization vector (IV)
 * to confidential energy telemetry so eavesdroppers cannot inspect consumption patterns.
 */
public class EncryptionDecorator extends DataStreamSecurityDecorator {

    private static final String ENCRYPTION_ALGORITHM = "AES/CBC/PKCS5Padding";
    // 16-byte fixed AES key for standard municipal smart grid deployment demo
    private static final byte[] AES_KEY = "SmartGrid#360Key".getBytes(StandardCharsets.UTF_8);
    private static final String PREFIX = "SC360-ENC::";
    private static final String DELIMITER = "::";

    public EncryptionDecorator(DataStream wrappedStream) {
        super(wrappedStream);
    }

    @Override
    public String writeData(String rawData) {
        // First process through inner layers
        String innerData = wrappedStream.writeData(rawData);

        try {
            // Generate random 16-byte IV
            byte[] iv = new byte[16];
            SecureRandom random = new SecureRandom();
            random.nextBytes(iv);
            IvParameterSpec ivSpec = new IvParameterSpec(iv);

            SecretKeySpec keySpec = new SecretKeySpec(AES_KEY, "AES");
            Cipher cipher = Cipher.getInstance(ENCRYPTION_ALGORITHM);
            cipher.init(Cipher.ENCRYPT_MODE, keySpec, ivSpec);

            byte[] encryptedBytes = cipher.doFinal(innerData.getBytes(StandardCharsets.UTF_8));
            String ivBase64 = Base64.getEncoder().encodeToString(iv);
            String cipherBase64 = Base64.getEncoder().encodeToString(encryptedBytes);

            return PREFIX + ivBase64 + DELIMITER + cipherBase64;
        } catch (Exception e) {
            throw new RuntimeException("Encryption failure in EncryptionDecorator: " + e.getMessage(), e);
        }
    }

    @Override
    public String readData(String securedData) {
        if (securedData == null || !securedData.startsWith(PREFIX)) {
            throw new SecurityException("Decryption Error: Missing SC360-ENC envelope prefix.");
        }

        try {
            String content = securedData.substring(PREFIX.length());
            String[] parts = content.split(DELIMITER, 2);
            if (parts.length != 2) {
                throw new SecurityException("Decryption Error: Corrupt ciphertext and IV format.");
            }

            byte[] iv = Base64.getDecoder().decode(parts[0]);
            byte[] cipherBytes = Base64.getDecoder().decode(parts[1]);

            IvParameterSpec ivSpec = new IvParameterSpec(iv);
            SecretKeySpec keySpec = new SecretKeySpec(AES_KEY, "AES");

            Cipher cipher = Cipher.getInstance(ENCRYPTION_ALGORITHM);
            cipher.init(Cipher.DECRYPT_MODE, keySpec, ivSpec);

            byte[] decryptedBytes = cipher.doFinal(cipherBytes);
            String decryptedPlaintext = new String(decryptedBytes, StandardCharsets.UTF_8);

            // Delegate to inner decorator/component
            return wrappedStream.readData(decryptedPlaintext);
        } catch (Exception e) {
            throw new SecurityException("Decryption failure in EncryptionDecorator: " + e.getMessage(), e);
        }
    }

    @Override
    public List<String> getSecurityLayers() {
        List<String> layers = super.getSecurityLayers();
        layers.add("Encryption Layer [AES/CBC/PKCS5Padding 128-bit Cipher with Dynamic IV]");
        return layers;
    }
}

package com.smartcity.pattern.decorator;

import java.util.List;

/**
 * Component Interface for the Decorator Pattern (Part A).
 * Defines the contract for transmitting and receiving energy grid sensor telemetry.
 * 
 * DESIGN PATTERN JUSTIFICATION:
 * Decorator allows dynamic attachment of responsibilities (Authentication, Encryption, Compression)
 * to an existing data stream object transparently at runtime, adhering to the Open/Closed Principle (OCP)
 * and Single Responsibility Principle (SRP).
 */
public interface DataStream {

    /**
     * Secures and formats an outgoing data payload through the active pipeline layers.
     * 
     * @param rawData The raw input string (e.g. JSON sensor reading)
     * @return Transformed, secured payload ready for network transit
     */
    String writeData(String rawData);

    /**
     * Reads, verifies, decrypts, and decompresses an incoming secure payload back to its original form.
     * 
     * @param securedData The incoming payload from the network
     * @return Decoded raw content
     */
    String readData(String securedData);

    /**
     * Returns an ordered list of security layers currently wrapping the core stream.
     * 
     * @return List of applied layer descriptions
     */
    List<String> getSecurityLayers();

    /**
     * Returns the stream or sensor identifier.
     * 
     * @return Stream ID
     */
    String getStreamId();
}

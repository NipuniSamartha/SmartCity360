package com.smartcity.service;

import com.smartcity.model.StreamProcessingResult;
import com.smartcity.pattern.decorator.AuthenticationDecorator;
import com.smartcity.pattern.decorator.CompressionDecorator;
import com.smartcity.pattern.decorator.DataStream;
import com.smartcity.pattern.decorator.EncryptionDecorator;
import com.smartcity.pattern.decorator.EnergyMeterDataStream;
import com.smartcity.repository.EnergyRepository;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Service managing composable security pipelines for energy grid telemetry (Part A - Decorator Pattern).
 */
public class EnergySecurityService {

    private final EnergyRepository energyRepository;

    public EnergySecurityService(EnergyRepository energyRepository) {
        this.energyRepository = energyRepository;
    }

    /**
     * Constructs a custom decorated data stream pipeline based on enabled layers
     * and processes an outgoing raw telemetry payload.
     */
    public StreamProcessingResult processOutgoingStream(String meterId, String rawPayload, 
                                                        boolean enableAuth, boolean enableEncrypt, 
                                                        boolean enableCompress) {
        StreamProcessingResult result = new StreamProcessingResult();
        result.setRawData(rawPayload);
        result.setOriginalBytes(rawPayload.getBytes(StandardCharsets.UTF_8).length);
        result.setAuthenticated(enableAuth);
        result.setEncrypted(enableEncrypt);
        result.setCompressed(enableCompress);

        try {
            // Step 1: Base Component
            DataStream pipeline = new EnergyMeterDataStream(meterId);

            // Dynamically attach requested decorator layers in standard security order:
            // 1. Compression (compress raw data first to maximize entropy/density)
            if (enableCompress) {
                pipeline = new CompressionDecorator(pipeline);
            }
            // 2. Encryption (encrypt compressed payload for confidentiality)
            if (enableEncrypt) {
                pipeline = new EncryptionDecorator(pipeline);
            }
            // 3. Authentication (sign outer envelope for transport integrity & non-repudiation)
            if (enableAuth) {
                pipeline = new AuthenticationDecorator(pipeline);
            }

            // Execute writing through decorated pipeline
            String processedData = pipeline.writeData(rawPayload);
            result.setProcessedData(processedData);
            result.setAppliedLayers(new ArrayList<>(pipeline.getSecurityLayers()));

            int processedBytes = processedData.getBytes(StandardCharsets.UTF_8).length;
            result.setProcessedBytes(processedBytes);

            if (result.getOriginalBytes() > 0) {
                double ratio = ((double) processedBytes / result.getOriginalBytes()) * 100.0;
                result.setCompressionRatio(Math.round(ratio * 10.0) / 10.0);
            }

            result.setSuccessful(true);
            result.setStatusMessage("Payload secured successfully across " + 
                                    (pipeline.getSecurityLayers().size() - 1) + " active security decorator layer(s).");
        } catch (Exception e) {
            result.setSuccessful(false);
            result.setStatusMessage("Stream processing failed: " + e.getMessage());
        }

        return result;
    }

    /**
     * Reverses the pipeline by reading and decoding an incoming secured stream.
     */
    public StreamProcessingResult decodeIncomingStream(String meterId, String securedPayload, 
                                                       boolean enableAuth, boolean enableEncrypt, 
                                                       boolean enableCompress) {
        StreamProcessingResult result = new StreamProcessingResult();
        result.setProcessedData(securedPayload);
        result.setProcessedBytes(securedPayload.getBytes(StandardCharsets.UTF_8).length);
        result.setAuthenticated(enableAuth);
        result.setEncrypted(enableEncrypt);
        result.setCompressed(enableCompress);

        try {
            // Re-construct the exact same pipeline structure
            DataStream pipeline = new EnergyMeterDataStream(meterId);
            if (enableCompress) {
                pipeline = new CompressionDecorator(pipeline);
            }
            if (enableEncrypt) {
                pipeline = new EncryptionDecorator(pipeline);
            }
            if (enableAuth) {
                pipeline = new AuthenticationDecorator(pipeline);
            }

            // Read through pipeline (outer to inner)
            String decodedData = pipeline.readData(securedPayload);
            result.setRawData(decodedData);
            result.setOriginalBytes(decodedData.getBytes(StandardCharsets.UTF_8).length);
            result.setAppliedLayers(new ArrayList<>(pipeline.getSecurityLayers()));
            result.setSuccessful(true);
            result.setStatusMessage("Stream verified, decrypted, and decompressed successfully! " +
                                    "Integrity verified by HMAC-SHA256 signature.");
        } catch (SecurityException se) {
            result.setSuccessful(false);
            result.setStatusMessage("Security Violation during stream decoding: " + se.getMessage());
        } catch (Exception e) {
            result.setSuccessful(false);
            result.setStatusMessage("Stream decoding error: " + e.getMessage());
        }

        return result;
    }

    public EnergyRepository getEnergyRepository() {
        return energyRepository;
    }
}
